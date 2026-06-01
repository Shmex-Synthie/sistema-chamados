package br.com.ti.chamados;

import java.util.Scanner;

public class Main {

    private static final SistemaDeChamado sistema = new SistemaDeChamado();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean executando = true;
        while (executando) {
            exibirMenu();
            int opcao = lerOpcao();

            switch (opcao) {
                case 1 -> adicionarChamado();
                case 2 -> atenderProximo();
                case 3 -> consultarProximo();
                case 4 -> exibirTamanho();
                case 5 -> exibirFila();
                case 0 -> executando = encerrar();
                default -> System.out.println("\nOpção inválida. Tente novamente.");
            }
        }

        scanner.close();
    }

    private static void adicionarChamado() {
        System.out.println("\n--- NOVO CHAMADO ---");
        System.out.print("Descrição do chamado : ");
        String descricao = scanner.nextLine().trim();

        if (descricao.isEmpty()) {
            System.out.println("  ⚠  Descrição não pode ser vazia.");
            return;
        }

        int prioridade = lerInteiro("Prioridade (0-9, maior = mais urgente): ");

        Chamado chamado = new Chamado(prioridade, descricao);
        sistema.adicionar(chamado);

        System.out.printf("%n Chamado adicionado com sucesso! Fila possui %d chamado(s).%n", sistema.tamanho());
    }

    private static void atenderProximo() {
        System.out.println("\n--- ATENDER PRÓXIMO CHAMADO ---");
        Chamado chamado = sistema.proximo();
        if (chamado == null) {
            System.out.println("Nenhum chamado na fila.");
        } else {
            System.out.println("Chamado atendido:");
            imprimirChamado(chamado);
            System.out.printf("Chamados restantes na fila: %d%n", sistema.tamanho());
        }
    }

    private static void consultarProximo() {
        System.out.println("\n--- CONSULTAR PRÓXIMO CHAMADO ---");
        Chamado chamado = sistema.consultarOProximo();
        if (chamado == null) {
            System.out.println("Nenhum chamado na fila.");
        } else {
            System.out.println("  Próximo a ser atendido:");
            imprimirChamado(chamado);
        }
    }

    private static void exibirTamanho() {
        System.out.printf("%n Chamados na fila: %d%n", sistema.tamanho());
    }

    private static void exibirFila() {
        System.out.println("\n--- FILA ATUAL (ordem de atendimento) ---");
        if (sistema.tamanho() == 0) {
            System.out.println("Fila vazia.");
            return;
        }
        System.out.println(sistema);
    }

    private static boolean encerrar() {
        System.out.println("\n  Encerrando o sistema. Até logo!");
        return false;
    }

    private static void exibirMenu() {
        System.out.println("\n║   Sistema de Fila de Chamados   ║");
        System.out.println("╚═════════════════════════════════╝");
        System.out.println("│           MENU PRINCIPAL        │");
        System.out.println("├─────────────────────────────────┤");
        System.out.println("│  1. Adicionar chamado           │");
        System.out.println("│  2. Atender próximo chamado     │");
        System.out.println("│  3. Consultar próximo chamado   │");
        System.out.println("│  4. Ver total de chamados       │");
        System.out.println("│  5. Listar toda a fila          │");
        System.out.println("│  0. Sair                        │");
        System.out.println("└─────────────────────────────────┘");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcao() {
        try {
            String linha = scanner.nextLine().trim();
            return Integer.parseInt(linha);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Informe um número inteiro.");
            }
        }
    }

    private static void imprimirChamado(Chamado c) {
        System.out.printf("Descrição: %s%n", c.getDescricao());
        System.out.printf("Prioridade: %d%n", c.getPrioridade());
        System.out.printf("Ordem: %d%n", c.getSequencia());
    }
}
