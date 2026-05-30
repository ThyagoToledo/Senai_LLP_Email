package br.com.senai.email.service;

import br.com.senai.email.model.ProcessedEmail;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Servidor de negócios para processamento de e-mails de acordo com as regras de E-mail Único do LeetCode.
 */
public class EmailService {

    /**
     * Processa um único endereço de e-mail e gera informações detalhadas de rastreamento.
     *
     * @param email Endereço de e-mail original
     * @return Objeto ProcessedEmail preenchido
     */
    public ProcessedEmail processEmail(String email) {
        if (email == null) {
            throw new IllegalArgumentException("E-mail não pode ser nulo");
        }

        ProcessedEmail processed = new ProcessedEmail(email.trim());
        String trimmed = email.trim();

        // Validação básica de estrutura: Deve conter exatamente um caractere '@'
        int atIndex = trimmed.indexOf('@');
        int lastAtIndex = trimmed.lastIndexOf('@');

        if (atIndex == -1 || atIndex != lastAtIndex || atIndex == 0 || atIndex == trimmed.length() - 1) {
            processed.setLocalPart(trimmed);
            processed.setDomainPart("");
            processed.setCleanLocalPart(trimmed);
            processed.setFinalEmail(trimmed);
            processed.setTransformationLog("ERRO: Formato de e-mail inválido. Deve conter exatamente um '@' com partes não vazias.");
            return processed;
        }

        String local = trimmed.substring(0, atIndex);
        String domain = trimmed.substring(atIndex + 1);

        processed.setLocalPart(local);
        processed.setDomainPart(domain);

        StringBuilder log = new StringBuilder();
        log.append(String.format("1. Separado: local='%s', domínio='%s'\n", local, domain));

        // Regra do sinal de mais '+': Ignorar tudo a partir do primeiro '+' no nome local
        String afterPlusRemoved = local;
        int plusIndex = local.indexOf('+');
        if (plusIndex != -1) {
            afterPlusRemoved = local.substring(0, plusIndex);
            log.append(String.format("2. Regra '+': '%s' -> ignorado pós '+' -> '%s'\n", local, afterPlusRemoved));
        } else {
            log.append(String.format("2. Regra '+': nenhum '+' encontrado -> '%s'\n", local));
        }

        // Regra do ponto '.': Remover todos os '.' no nome local
        String afterDotsRemoved = afterPlusRemoved.replace(".", "");
        if (afterPlusRemoved.contains(".")) {
            log.append(String.format("3. Regra '.': '%s' -> pontos removidos -> '%s'\n", afterPlusRemoved, afterDotsRemoved));
        } else {
            log.append(String.format("3. Regra '.': nenhum ponto encontrado -> '%s'\n", afterPlusRemoved));
        }

        processed.setCleanLocalPart(afterDotsRemoved);

        // Domínio não sofre alterações
        String finalEmail = afterDotsRemoved + "@" + domain;
        processed.setFinalEmail(finalEmail);
        log.append(String.format("4. Resultado final: '%s'\n", finalEmail));

        processed.setTransformationLog(log.toString().trim());
        return processed;
    }

    /**
     * Processa uma lista de e-mails, identifica os e-mails únicos e calcula o resultado total.
     *
     * @param emails Array de endereços de e-mail originais
     * @return Lista de e-mails processados com marcações de unicidade e rastreamento
     */
    public List<ProcessedEmail> processEmails(String[] emails) {
        if (emails == null) {
            return new ArrayList<>();
        }

        List<ProcessedEmail> result = new ArrayList<>();
        Set<String> uniqueEmails = new HashSet<>();

        for (String email : emails) {
            if (email == null || email.trim().isEmpty()) {
                continue;
            }
            
            ProcessedEmail processed = processEmail(email);
            
            // Só validamos unicidade para e-mails válidos estruturalmente
            if (!processed.getTransformationLog().startsWith("ERRO")) {
                if (!uniqueEmails.contains(processed.getFinalEmail())) {
                    uniqueEmails.add(processed.getFinalEmail());
                    processed.setUnique(true);
                } else {
                    processed.setUnique(false);
                }
            } else {
                processed.setUnique(false);
            }
            
            result.add(processed);
        }

        return result;
    }

    /**
     * Conta diretamente a quantidade de e-mails únicos (método compatível com assinatura do LeetCode).
     *
     * @param emails Array de e-mails
     * @return Quantidade de e-mails únicos
     */
    public int numUniqueEmails(String[] emails) {
        if (emails == null) {
            return 0;
        }
        
        Set<String> uniqueEmails = new HashSet<>();
        for (String email : emails) {
            if (email == null) continue;
            String trimmed = email.trim();
            int atIndex = trimmed.indexOf('@');
            if (atIndex <= 0 || atIndex != trimmed.lastIndexOf('@') || atIndex == trimmed.length() - 1) {
                continue; // Ignora e-mails mal formatados
            }
            
            String local = trimmed.substring(0, atIndex);
            String domain = trimmed.substring(atIndex + 1);
            
            int plusIndex = local.indexOf('+');
            if (plusIndex != -1) {
                local = local.substring(0, plusIndex);
            }
            
            local = local.replace(".", "");
            uniqueEmails.add(local + "@" + domain);
        }
        return uniqueEmails.size();
    }
}
