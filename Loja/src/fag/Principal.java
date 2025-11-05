package fag;

import fag.objetos.Mercadoria;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {

    private static Scanner scanner = new Scanner(System.in);
    private static List<Mercadoria> mercadorias = new ArrayList<>();

    private static double saldoCaixa = 400.0;
    private static int notas50 = 5;
    private static int notas20 = 5;
    private static int notas10 = 5;

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro();

            switch (opcao) {
                case 1 -> cadastrarMercadoria();
                case 2 -> listarMercadorias();
                case 3 -> realizarVenda();
                case 4 -> exibirCaixaEValores();
                case 5 -> System.out.println("Sistema encerrado.");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 5);
    }

    private static void exibirMenu() {
        System.out.println("\n--- Menu da Loja ---");
        System.out.println("1 - Cadastrar mercadoria");
        System.out.println("2 - Listar mercadorias");
        System.out.println("3 - Realizar venda");
        System.out.println("4 - Mostrar saldo do caixa e notas disponíveis");
        System.out.println("5 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void cadastrarMercadoria() {
        System.out.print("Informe o nome da mercadoria: ");
        String nome = scanner.nextLine().trim();

        if (nome.isEmpty()) {
            System.out.println("Nome inválido.");
            return;
        }

        if (mercadoriaExiste(nome)) {
            System.out.println("Mercadoria já cadastrada.");
            return;
        }

        System.out.print("Informe o preço: R$ ");
        double preco = lerDouble();
        if (preco <= 0) {
            System.out.println("Preço inválido.");
            return;
        }

        System.out.print("Informe o estoque inicial: ");
        int estoque = lerInteiro();
        if (estoque < 0) {
            System.out.println("Estoque inválido.");
            return;
        }

        mercadorias.add(new Mercadoria(nome, preco, estoque));
        System.out.println("Mercadoria cadastrada com sucesso.");
    }

    private static boolean mercadoriaExiste(String nome) {
        return mercadorias.stream()
                .anyMatch(m -> m.getDescricao().equalsIgnoreCase(nome));
    }

    private static void listarMercadorias() {
        if (mercadorias.isEmpty()) {
            System.out.println("Nenhuma mercadoria cadastrada.");
            return;
        }

        System.out.println("Mercadorias cadastradas:");
        mercadorias.forEach(System.out::println);
    }

    private static void realizarVenda() {
        System.out.print("Informe o nome da mercadoria para venda: ");
        String nome = scanner.nextLine().trim();

        Mercadoria mercadoria = buscarMercadoria(nome);
        if (mercadoria == null) {
            System.out.println("Mercadoria não encontrada.");
            return;
        }

        System.out.print("Quantidade desejada: ");
        int quantidade = lerInteiro();

        if (quantidade <= 0) {
            System.out.println("Quantidade inválida.");
            return;
        }

        if (quantidade > mercadoria.getEstoque()) {
            System.out.println("Estoque insuficiente.");
            return;
        }

        double total = mercadoria.getPreco() * quantidade;
        System.out.printf("Total da compra: R$ %.2f%n", total);

        System.out.print("Digite o valor pago: R$ ");
        double valorPago = lerDouble();

        if (valorPago < total) {
            System.out.println("Valor pago insuficiente.");
            return;
        }

        double troco = valorPago - total;

        if (!temTrocoDisponivel(troco)) {
            System.out.println("Não há notas suficientes para devolver o troco.");
            return;
        }

        mercadoria.setEstoque(mercadoria.getEstoque() - quantidade);
        atualizarCaixa(total, troco);
        entregarTroco(troco);

        System.out.printf("Venda concluída com sucesso! Troco devolvido: R$ %.2f%n", troco);
    }

    private static Mercadoria buscarMercadoria(String nome) {
        return mercadorias.stream()
                .filter(m -> m.getDescricao().equalsIgnoreCase(nome))
                .findFirst()
                .orElse(null);
    }

    private static boolean temTrocoDisponivel(double troco) {
        int valor = (int) Math.round(troco);

        int usarNotas50 = Math.min(valor / 50, notas50);
        valor -= usarNotas50 * 50;

        int usarNotas20 = Math.min(valor / 20, notas20);
        valor -= usarNotas20 * 20;

        int usarNotas10 = Math.min(valor / 10, notas10);
        valor -= usarNotas10 * 10;

        return valor == 0;
    }

    private static void entregarTroco(double troco) {
        int valor = (int) Math.round(troco);

        while (valor >= 50 && notas50 > 0) {
            valor -= 50;
            notas50--;
            System.out.println("Devolvida nota de R$50");
        }

        while (valor >= 20 && notas20 > 0) {
            valor -= 20;
            notas20--;
            System.out.println("Devolvida nota de R$20");
        }

        while (valor >= 10 && notas10 > 0) {
            valor -= 10;
            notas10--;
            System.out.println("Devolvida nota de R$10");
        }
    }

    private static void atualizarCaixa(double total, double troco) {
        saldoCaixa += (total - troco);
    }

    private static void exibirCaixaEValores() {
        System.out.printf("Saldo em caixa: R$ %.2f%n", saldoCaixa);
        System.out.println("Notas disponíveis:");
        System.out.printf("R$ 50: %d%n", notas50);
        System.out.printf("R$ 20: %d%n", notas20);
        System.out.printf("R$ 10: %d%n", notas10);
    }

    private static int lerInteiro() {
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Digite um número inteiro válido: ");
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    private static double lerDouble() {
        while (!scanner.hasNextDouble()) {
            scanner.nextLine();
            System.out.print("Digite um número válido: ");
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }
}