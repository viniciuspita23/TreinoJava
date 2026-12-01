package ExerciciosLogica.Exercicio05;

public class Main {
    public static void main(String[] args) {
        /*
        Caixa de vendas
        O sistema guarda até 20 vendas (só o valor de cada uma).
        Menu: registrar venda, listar vendas, ver relatório, sair.
        Relatório: total vendido, maior venda, média e quantas vendas ficaram acima da média.
        Regra de negócio: venda acima de R$ 500 recebe 10% de desconto (aplique antes de guardar). Venda com valor zero ou negativo é recusada.
         */

        SistemaVendas sistemaVendas = new SistemaVendas();
        sistemaVendas.sistemaVendas();



    }
}
