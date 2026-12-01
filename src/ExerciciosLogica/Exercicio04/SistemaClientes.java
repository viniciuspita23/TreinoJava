package ExerciciosLogica.Exercicio04;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class SistemaClientes {

    private List<Cliente> clientes = new ArrayList<>();

    Scanner scanner = new Scanner(System.in);

    public void sistema() {
        int menu = 0;
        while (menu != 5) {
            System.out.println("===== Menu =====");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Buscar cliente pelo nome");
            System.out.println("4 - Listar clientes maiores e menores de idade");
            System.out.println("5 - Sair");
            menu = scanner.nextInt();
            scanner.nextLine(); //Quebra de linha

            switch (menu) {
                case 1:
                    cadastroCliente();
                    break;
                case 2:
                    listarClientes();
                    break;
                case 3:
                    buscarCliente();
                    break;
                case 4:
                    listarClientePorIdade();
                    break;
                case 5:
                    System.out.println("Saindo.....");
                    break;
                default:
                    System.out.println("Digite um número válido do menu!");
            }
        }
    }

    //Cadastro de cliente
    public void cadastroCliente(){
        boolean idadeCerta = true;
        int idade = -1;

        System.out.println("Nome: ");
        String nome = scanner.nextLine();

        System.out.println("Idade: ");
        while (idadeCerta) {
            idade = scanner.nextInt();

            if (idade >= 0 && idade <=130) {
                idadeCerta = false;
                Cliente cliente = new Cliente(nome, idade);
                clientes.add(cliente);
                System.out.println("Cliente cadastrado!");
            } else {
                System.out.println("Idade precisa ser igual ou maior que 0, digite novamente: ");
            }
        }
    }

    //Listar clientes
    public void listarClientes(){
        for (Cliente cliente : clientes){
            System.out.println("Nome: " + cliente.getNome() + " | Idade: " + cliente.getIdade());
        }
    }

    //Buscar cliente pelo nome
    public void buscarCliente(){
        boolean clienteEncontrado = false;

        System.out.println("Digite o nome do cliente que você quer buscar: ");
        String nomeBusca = scanner.nextLine();
         for (Cliente cliente : clientes){
             if (cliente.getNome().equals(nomeBusca)){
                 clienteEncontrado = true;
                 System.out.println("Cliente encontrado!");
                 System.out.println("Nome: " + cliente.getNome());
                 System.out.println("Idade: " + cliente.getIdade());
             }
         }
         if (!clienteEncontrado){
             System.out.println("Cliente não encontrado!");
         }
    }

    //Listar clientes maiores e menores de idade
    public void listarClientePorIdade(){
        for (Cliente cliente : clientes){
            String classificacao = cliente.maiorIdade() ? "Maior de idade" : "Menor de idade";
            System.out.println("Nome: " + cliente.getNome() + " | Idade: " + cliente.getIdade() + " - " + classificacao);
        }
    }
}

