package br.com.senai.email.ui;

import br.com.senai.email.model.ProcessedEmail;
import br.com.senai.email.service.EmailService;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Interface gráfica via terminal (Console CLI) para interação com o Processador de E-mails Únicos.
 */
public class ConsoleUI {
    private final EmailService emailService;
    private final Scanner scanner;

    public ConsoleUI() {
        this.emailService = new EmailService();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        boolean rodando = true;
        while (rodando) {
            exibirBanner();
            exibirMenu();
            String opcao = obterEntrada("Escolha uma opção: ").trim();

            switch (opcao) {
                case "1":
                    processarEntradasManuais();
                    break;
                case "2":
                    rodarExemplosLeetCode();
                    break;
                case "3":
                    exibirSobreRegras();
                    break;
                case "4":
                    rodando = false;
                    System.out.println("\n Obrigado por usar o Processador de E-mails Únicos! Até mais.\n");
                    break;
                default:
                    System.out.println("\n[AVISO] Opção inválida. Por favor, digite um número de 1 a 4.");
                    aguardarTecla();
            }
        }
    }

    private void exibirBanner() {
        System.out.println("==========================================================================");
        System.out.println("     ____                           __                     __             ");
        System.out.println("    / __ \\_________  ________  ____/ /_  ______  _______  / /_  _______   ");
        System.out.println("   / /_/ / ___/ __ \\/ ___/ _ \\/ ___/ __ \\/ / / / / ___/ _ \\/ / / / / ___/   ");
        System.out.println("  / ____/ /  / /_/ / /__/  __(__  ) /_/ / /_/ / / /__/  __/ / /_/ (__  )    ");
        System.out.println(" /_/   /_/   \\____/\\___/\\___/____/_.___/\\__,_/  \\___/\\___/_/\\__,_/____/     ");
        System.out.println("                                                                          ");
        System.out.println("            S I S T E M A   D E   E - M A I L S   Ú N I C O S             ");
        System.out.println("                     SENAI - LLP - LEETCODE 929                           ");
        System.out.println("==========================================================================");
    }

    private void exibirMenu() {
        System.out.println(" 1. Inserir e processar lista de e-mails manualmente");
        System.out.println(" 2. Executar exemplos padrão do LeetCode (Exemplo 1 e 2)");
        System.out.println(" 3. Ver explicações das regras de simplificação de e-mail");
        System.out.println(" 4. Sair do programa");
        System.out.println("==========================================================================");
    }

    private void processarEntradasManuais() {
        System.out.println("\n--- PROCESSAMENTO MANUAL DE E-MAILS ---");
        System.out.println("Insira os e-mails separados por vírgula ou digite-os um a um.");
        System.out.println("Exemplo: test.email+alex@leetcode.com, test.e.mail+bob@leetcode.com");
        System.out.println("Para encerrar a entrada manual digitando um por um, digite 'FIM'.");
        
        String input = obterEntrada("Digite a lista ou o primeiro e-mail: ").trim();
        List<String> emailList = new ArrayList<>();

        if (input.toUpperCase().equals("FIM") || input.isEmpty()) {
            System.out.println("[AVISO] Nenhuma entrada fornecida.");
            aguardarTecla();
            return;
        }

        if (input.contains(",")) {
            // Entrada múltipla separada por vírgula
            String[] partes = input.split(",");
            for (String parte : partes) {
                if (!parte.trim().isEmpty()) {
                    emailList.add(parte.trim());
                }
            }
        } else {
            // Entrada um a um
            emailList.add(input);
            while (true) {
                String proximo = obterEntrada("Próximo e-mail (ou 'FIM' para processar): ").trim();
                if (proximo.toUpperCase().equals("FIM")) {
                    break;
                }
                if (!proximo.isEmpty()) {
                    emailList.add(proximo);
                }
            }
        }

        if (emailList.isEmpty()) {
            System.out.println("[AVISO] Nenhum e-mail adicionado.");
            aguardarTecla();
            return;
        }

        processarExibirResultados(emailList.toArray(new String[0]));
    }

    private void rodarExemplosLeetCode() {
        System.out.println("\n--- EXECUTANDO EXEMPLOS DO LEETCODE ---");
        
        System.out.println("\n>>> Caso de Teste 1 (Exemplo LeetCode):");
        String[] exemplo1 = {
            "test.email+alex@leetcode.com",
            "test.e.mail+bob.cathy@leetcode.com",
            "testemail+david@lee.tcode.com"
        };
        processarExibirResultados(exemplo1);

        System.out.println("\n>>> Caso de Teste 2 (Exemplo LeetCode):");
        String[] exemplo2 = {
            "a@leetcode.com",
            "b@leetcode.com",
            "c@leetcode.com"
        };
        processarExibirResultados(exemplo2);
    }

    private void processarExibirResultados(String[] emails) {
        List<ProcessedEmail> resultado = emailService.processEmails(emails);
        
        System.out.println("\n+---------------------------------------------------------------------------------------------------------+");
        System.out.printf("| %-38s | %-38s | %-15s |\n", "E-mail Original", "E-mail Destino (Simplificado)", "Status");
        System.out.println("+---------------------------------------------------------------------------------------------------------+");
        
        int unicosContador = 0;
        for (ProcessedEmail pe : resultado) {
            String status = pe.isUnique() ? "ÚNICO" : "DUPLICADO";
            if (pe.getTransformationLog().startsWith("ERRO")) {
                status = "INVÁLIDO";
            } else if (pe.isUnique()) {
                unicosContador++;
            }
            
            System.out.printf("| %-38s | %-38s | %-15s |\n", 
                truncar(pe.getOriginalEmail(), 38), 
                truncar(pe.getFinalEmail(), 38), 
                status);
        }
        System.out.println("+---------------------------------------------------------------------------------------------------------+");
        System.out.printf("  Total de E-mails Analisados: %d | E-mails Únicos Efetivos que Receberam Mensagens: %d\n", emails.length, unicosContador);
        System.out.println("+---------------------------------------------------------------------------------------------------------+");

        System.out.println("\nQuer visualizar o rastreamento passo a passo da simplificação?");
        String verDetalhes = obterEntrada("Digitar 'S' para SIM, ou qualquer outra tecla para continuar: ").trim();
        
        if (verDetalhes.toUpperCase().equals("S")) {
            System.out.println("\n--- RASTREAMENTO DETALHADO DO PROCESSAMENTO ---");
            for (int i = 0; i < resultado.size(); i++) {
                ProcessedEmail pe = resultado.get(i);
                System.out.printf("\n[E-mail %d] %s\n", i + 1, pe.getOriginalEmail());
                System.out.println(pe.getTransformationLog());
                System.out.println("Status final: " + (pe.getTransformationLog().startsWith("ERRO") ? "Inválido (ignorado)" : pe.isUnique() ? "Único" : "Duplicado (ignorado)"));
                System.out.println("--------------------------------------------------------------------------------");
            }
        }
        aguardarTecla();
    }

    private void exibirSobreRegras() {
        System.out.println("\n==========================================================================");
        System.out.println("            REGRAS DE SIMPLIFICAÇÃO DE E-MAILS (LEETCODE 929)             ");
        System.out.println("==========================================================================");
        System.out.println("Todo e-mail válido consiste de um Nome Local e um Nome de Domínio separados");
        System.out.println("pelo símbolo '@'. Ex: local@dominio.com\n");
        System.out.println("Regra 1: Pontos '.' no Nome Local");
        System.out.println("  Se você adicionar pontos entre alguns caracteres no nome local de um");
        System.out.println("  endereço de e-mail, as mensagens enviadas para esse endereço serão");
        System.out.println("  encaminhadas para o mesmo endereço sem os pontos.");
        System.out.println("  * Ex: 'alice.z@leetcode.com' e 'alicez@leetcode.com' são idênticos.");
        System.out.println("  * Nota: Esta regra NÃO se aplica ao nome de domínio (após o '@').\n");
        System.out.println("Regra 2: Sinal de mais '+' no Nome Local");
        System.out.println("  Se você adicionar um sinal de mais '+' no nome local, tudo após o primeiro");
        System.out.println("  sinal de mais será ignorado.");
        System.out.println("  * Ex: 'm.y+name@email.com' vira 'my@email.com' (remove pontos e ignora '+name').");
        System.out.println("  * Nota: Esta regra NÃO se aplica ao nome de domínio (após o '@').\n");
        System.out.println("O sistema filtra duplicatas aplicando ambas as regras e contando quantos");
        System.out.println("e-mails reais e únicos receberão as mensagens.");
        System.out.println("==========================================================================");
        aguardarTecla();
    }

    private String obterEntrada(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private void aguardarTecla() {
        System.out.print("\nPressione Enter para continuar...");
        scanner.nextLine();
    }

    private String truncar(String texto, int largura) {
        if (texto == null) return "";
        if (texto.length() <= largura) return texto;
        return texto.substring(0, largura - 3) + "...";
    }
}
