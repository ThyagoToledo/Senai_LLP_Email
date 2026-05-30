package br.com.senai.email;

import br.com.senai.email.ui.ConsoleUI;

/**
 * Ponto de entrada (Entry Point) principal para a aplicação Processador de E-mails Únicos.
 */
public class Main {
    public static void main(String[] args) {
        ConsoleUI ui = new ConsoleUI();
        ui.iniciar();
    }
}
