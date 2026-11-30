package ExerciciosLogica.Exercicio03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*
        Missão: o dono da loja quer controlar até 5 produtos.
        Menu: 1 cadastrar produto, 2 listar produtos, 3 mostrar valor total do estoque, 0 sair.
        Cada produto tem nome, preço e quantidade.
        Validação: o preço deve ser maior que 0 e a quantidade não pode ser negativa. Se o usuário digitar errado, pergunte de novo até acertar.
        Listagem: ao lado de cada produto, mostre "ESTOQUE BAIXO" se a quantidade for menor que 5, ou "OK" se não for. Tente usar o ternário.
        Valor total: soma de preço × quantidade de todos os produtos cadastrados.
        Se já houver 5 produtos, avise "Estoque cheio!". (É a variação que ficou pendente do exercício dos ninjas, vale resolver aqui.)
        */

        String[] produto = new String[5];
        double[] preco = new double[5];
        int[] quantidade = new int [5];
        int menu = -1;

        while (menu != 0){
            System.out.println("Menu");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Mostrar valor total do estoque");
            System.out.println("0 - Sair");
            Scanner scanner = new Scanner(System.in);
            menu = scanner.nextInt();
            scanner.nextLine();
            switch (menu){
                case 1:
                    // Variável para controlar a repetição do cadastro
                    boolean condicaoCerta = true;

                    // Conta quantos produtos já estão cadastrados
                    int totalProdutos = 0;

                    for (int i = 0; i < produto.length; i++) {

                        // Se a posição NÃO for null, existe um produto cadastrado
                        if (produto[i] != null) {
                            totalProdutos++;
                        }
                    }

                    // Depois de contar todas as posições, verifica se está cheio
                    if (totalProdutos == 5) {

                        System.out.println("Estoque cheio, impossível realizar cadastro!");

                    } else {

                        // Se não estiver cheio, procura uma posição vazia
                        for (int i = 0; i < produto.length; i++) {

                            // Encontrou uma posição disponível
                            if (produto[i] == null) {

                                while (condicaoCerta) {

                                    boolean condicaoPreco = true;
                                    boolean condicaoQtd = true;

                                    System.out.println("Nome produto: ");
                                    String nomeProd = scanner.nextLine();
                                    produto[i] = nomeProd;

                                    System.out.println("Preço produto: ");

                                    // Validação do preço
                                    while (condicaoPreco) {

                                        double precoProd = scanner.nextDouble();

                                        if (precoProd > 0) {
                                            preco[i] = precoProd;
                                            condicaoPreco = false;

                                            System.out.println("Quantidade produto (UN): ");

                                            // Validação da quantidade
                                            while (condicaoQtd) {

                                                int qtd = scanner.nextInt();

                                                if (qtd >= 0) {
                                                    quantidade[i] = qtd;
                                                    condicaoQtd = false;

                                                    System.out.println("Pré cadastro realizado!");

                                                } else {
                                                    System.out.println("Quantidade não pode ser negativa. Insira novamente.");
                                                }
                                            }

                                        } else {
                                            System.out.println("Preço precisa ser maior que 0, insira novamente.");
                                        }
                                    }

                                    System.out.println("Realizou o cadastro correto?");
                                    System.out.println("1 - Sim, encerrar cadastro!");
                                    System.out.println("2 - Não, refazer!");

                                    int cadastroCorreto = scanner.nextInt();
                                    scanner.nextLine();

                                    if (cadastroCorreto == 1) {

                                        condicaoCerta = false;
                                        System.out.println("Produto cadastrado!");

                                    } else {

                                        // Limpa os dados da posição para permitir refazer
                                        produto[i] = null;
                                        preco[i] = 0;
                                        quantidade[i] = 0;

                                        System.out.println("Cadastrando novamente!");
                                    }
                                }
                                // Sai do for depois de concluir o cadastro
                                break;
                            }
                        }
                    }
                    break;
                case 2:
                    for (int i = 0; i < produto.length; i++) {
                        if (produto[i] != null){
                            if (preco[i] != 0) {
                                if (quantidade[i] != 0 && quantidade[i] < 5) {
                                    System.out.println("Nome: " + produto[i] + " | Preco: " + preco[i] + " | Quantidade: " + quantidade[i] + " - ESTOQUE BAIXO");

                                } else {
                                    System.out.println("Nome: " + produto[i] + " | Preco: " + preco[i] + " | Quantidade: " + quantidade[i] + " - ESTOQUE OK");
                                }
                            }
                        }
                    }
                    break;
                case 3:
                    double total = 0;
                    for (int i = 0; i < produto.length; i++) {
                        if (produto[i] != null){
                           total += quantidade[i] * preco[i];
                        }
                    }
                    System.out.println("O valor total em estoque é de: " + total);
                    break;
                case 0:
                    System.out.println("Saindo...");
                default:
                    System.out.println("Opção inválida, digite uma opção válida!");
            }
        }

    }
}
