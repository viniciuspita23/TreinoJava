package ExerciciosLogica.Exercicio02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String ninja[] = new String[10];
        int opcaoMenu = -1;
        String nomeNinja = "";

        while (opcaoMenu != 3) {
            System.out.println("===== Gestão de cadastro de Ninjas =====");
            System.out.println("1 - Cadastrar ninja");
            System.out.println("2 - Listar ninjas");
            System.out.println("3 - Sair do programa");
            System.out.println("Escolha uma opção do menu");
            opcaoMenu = scanner.nextInt();
            scanner.nextLine();
            switch (opcaoMenu){
                case 1:
                    System.out.println("Digite o nome do ninja: ");
                    nomeNinja = scanner.nextLine();
                    for (int i = 0; i < ninja.length ; i++) {
                        if (ninja[i] == null){
                            ninja[i] = nomeNinja;
                            break;
                        }
                    }
                    break;
                case 2:
                    for (int i = 0; i < ninja.length ; i++){
                        if (ninja[i] != null){
                            System.out.println(ninja[i]);
                        }
                    }
                    break;
                case 3:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Digite uma opção válida!");
                    break;
            }
        }
    }
}
