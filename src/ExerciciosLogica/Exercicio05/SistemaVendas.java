package ExerciciosLogica.Exercicio05;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaVendas {
    private List<Vendas> venda = new ArrayList<>();

    Scanner scanner = new Scanner(System.in);

    public void sistemaVendas(){
        int menu = 0;

        while (menu != 4){
            System.out.println("+++++ MENU +++++");
            System.out.println("1 - Registrar venda");
            System.out.println("2 - Listar vendas");
            System.out.println("3 - Relatórios");
            System.out.println("4 - Sair");

            menu = scanner.nextInt();
            scanner.nextLine();
            switch (menu){
                case 1:
                    registrarVenda();
                    break;
                case 2:
                    listarVendas();
                    break;
                case 3:
                    System.out.println("+++++ MENU DE RELATÓRIOS +++++");
                    System.out.println("1 - Total vendido");
                    System.out.println("2 - Maior venda");
                    System.out.println("3 - Média");
                    System.out.println("4 - Quantidade de vendas acima da média");
                    int submenu = 0;
                    submenu = scanner.nextInt();
                    scanner.nextLine(); //Quebra de linha

                    switch (submenu){
                        case 1:
                            totalVendas();
                            break;
                        case 2:
                            maiorVenda();
                            break;
                        case 3:
                            mediaVendas();
                            break;
                        case 4:
                            qtdAcimaMedia();
                            break;
                    }
                    break;
                case 4:
                    System.out.println("Saindo.....");
                    break;
                default:
                    System.out.println("Digite uma opção válida no menu!");
            }
        }
    }

    //Registrar venda case 1
    public void registrarVenda(){
        boolean precoCorreto = true;
        boolean quantidadeCorreta = true;

        System.out.println("Produto: ");
        String nome = scanner.nextLine();

        while (precoCorreto){
            System.out.println("Preço: ");
            double preco = scanner.nextDouble();
            scanner.nextLine(); //Quebra de linha

            if (preco > 0){
                precoCorreto = false;

                while (quantidadeCorreta){
                    System.out.println("Quantidade: ");
                    int qtd = scanner.nextInt();
                    if (qtd > 0){
                        quantidadeCorreta = false;
                        Vendas vendas = new Vendas(nome, preco, qtd);
                        System.out.println("Total venda: " + vendas.getVendaUnitaria());
                        venda.add(vendas);
                        System.out.println("Venda realizada!");
                    } else {
                        System.out.println("Quantidade precisa ser maior que 0, insira novamente!");
                    }
                }
            } else {
                System.out.println("Preco precisa ser maior que 0, insira novamente!");
            }
        }
    }

    //Listar vendas case 2
    public void listarVendas(){
        for (Vendas vendas : venda){
            System.out.println("Produto: " + vendas.getNome() + " | Preço: " + vendas.getPreco() + " | Quantidade: " + vendas.getQtd() + " | Total: " + vendas.getVendaUnitaria());
        }
    }

    //Total vendido case 3 subcase 1
    public void totalVendas(){
        double total = 0;
        for (Vendas vendas : venda){
            total += vendas.getVendaUnitaria();
        }
        System.out.println("O total de vendas é de: " + total);
    }

    //Maior venda case 3 subcase 2
    public void maiorVenda(){
        double maiorVenda = 0;

        for (Vendas vendas : venda){
            if (vendas.getVendaUnitaria() > maiorVenda){
                maiorVenda = vendas.getVendaUnitaria();
            }
        }
        System.out.println("A maior venda é a de valor: " + maiorVenda);
    }

    //Média de vendas case 3 subcase 3
    public void mediaVendas(){
        double total = 0;

        if (venda.isEmpty()) {
            System.out.println("Nenhuma venda cadastrada.");
            return;
        }

        for (Vendas vendas : venda){
            total += vendas.getVendaUnitaria();
        }
        total /= venda.size();
        System.out.println("A média das vendas é de: " + total);
    }

    //Qunatidade acima da média case 3 subcase 4
    public void qtdAcimaMedia(){
        double total = 0;
        int quantidade = 0;

        if (venda.isEmpty()) {
            System.out.println("Nenhuma venda cadastrada.");
            return;
        }

        for (Vendas vendas : venda){
            total += vendas.getVendaUnitaria();
        }
        total /= venda.size();

        for (Vendas vendas : venda){
            if (vendas.getVendaUnitaria() > total){
                quantidade++;
            }
        }
        System.out.println("A quantidade de vendas acima da média é: " + quantidade);
    }

}
