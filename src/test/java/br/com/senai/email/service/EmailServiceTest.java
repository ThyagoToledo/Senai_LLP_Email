package br.com.senai.email.service;

import static org.junit.jupiter.api.Assertions.*;

import br.com.senai.email.model.ProcessedEmail;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Testes unitários para validar a lógica de e-mails únicos do LeetCode 929.
 */
public class EmailServiceTest {
    private EmailService emailService;

    @BeforeEach
    public void setUp() {
        emailService = new EmailService();
    }

    @Test
    public void testLeetCodeExample1() {
        String[] emails = {
            "test.email+alex@leetcode.com",
            "test.e.mail+bob.cathy@leetcode.com",
            "testemail+david@lee.tcode.com"
        };
        int count = emailService.numUniqueEmails(emails);
        assertEquals(2, count, "Exemplo 1 do LeetCode deve retornar 2 e-mails únicos.");

        List<ProcessedEmail> processed = emailService.processEmails(emails);
        assertEquals(3, processed.size());
        
        // "testemail@leetcode.com" é o primeiro
        assertTrue(processed.get(0).isUnique());
        assertEquals("testemail@leetcode.com", processed.get(0).getFinalEmail());

        // "testemail@leetcode.com" é duplicado (segundo)
        assertFalse(processed.get(1).isUnique());
        assertEquals("testemail@leetcode.com", processed.get(1).getFinalEmail());

        // "testemail@lee.tcode.com" é o terceiro (único por causa do domínio diferente)
        assertTrue(processed.get(2).isUnique());
        assertEquals("testemail@lee.tcode.com", processed.get(2).getFinalEmail());
    }

    @Test
    public void testLeetCodeExample2() {
        String[] emails = {
            "a@leetcode.com",
            "b@leetcode.com",
            "c@leetcode.com"
        };
        int count = emailService.numUniqueEmails(emails);
        assertEquals(3, count, "Exemplo 2 do LeetCode deve retornar 3 e-mails únicos.");
    }

    @Test
    public void testDotsRule() {
        // Pontos são removidos apenas no nome local
        ProcessedEmail pe1 = emailService.processEmail("alice.z@leetcode.com");
        ProcessedEmail pe2 = emailService.processEmail("alicez@leetcode.com");
        assertEquals("alicez@leetcode.com", pe1.getFinalEmail());
        assertEquals("alicez@leetcode.com", pe2.getFinalEmail());

        // Pontos NÃO são removidos do domínio
        ProcessedEmail peDomain = emailService.processEmail("alice@lee.tcode.com");
        assertEquals("alice@lee.tcode.com", peDomain.getFinalEmail());
    }

    @Test
    public void testPlusRule() {
        // Tudo após o primeiro sinal de mais é ignorado no nome local
        ProcessedEmail pe1 = emailService.processEmail("m.y+name@email.com");
        assertEquals("my@email.com", pe1.getFinalEmail());

        ProcessedEmail pe2 = emailService.processEmail("test+alex+bob@leetcode.com");
        assertEquals("test@leetcode.com", pe2.getFinalEmail());
    }

    @Test
    public void testCombinedRules() {
        // Ambas as regras aplicadas
        ProcessedEmail pe = emailService.processEmail("a.b+c.d@e.f.com");
        assertEquals("ab@e.f.com", pe.getFinalEmail());
    }

    @Test
    public void testInvalidAndEdgeCaseEmails() {
        // Sem o caractere @
        ProcessedEmail peNoAt = emailService.processEmail("invalidemail.com");
        assertTrue(peNoAt.getTransformationLog().contains("ERRO"));

        // Múltiplos @
        ProcessedEmail peMultiAt = emailService.processEmail("a@b@c.com");
        assertTrue(peMultiAt.getTransformationLog().contains("ERRO"));

        // Nome local vazio
        ProcessedEmail peEmptyLocal = emailService.processEmail("@leetcode.com");
        assertTrue(peEmptyLocal.getTransformationLog().contains("ERRO"));

        // Domínio vazio
        ProcessedEmail peEmptyDomain = emailService.processEmail("test@");
        assertTrue(peEmptyDomain.getTransformationLog().contains("ERRO"));
    }
}
