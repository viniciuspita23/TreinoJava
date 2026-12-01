package ExerciciosLogica.Exercicio04;

public class Main {
    public static void main(String[] args) {
        /*
        Cadastro de clientes
        Menu: cadastrar, listar, buscar cliente pelo nome, contar clientes maiores de idade, sair.
        Cada cliente tem nome e idade. Rejeite idade menor que 0 ou maior que 120.
        Na listagem, mostre "maior" ou "menor de idade" com ternário.
        Conceito novo para você pesquisar na aula 06: como comparar duas String na busca. Teste == e depois o metodo equals e observe a diferença.
             */

        SistemaClientes sistemaClientes = new SistemaClientes();
        sistemaClientes.sistema();

    }
}
