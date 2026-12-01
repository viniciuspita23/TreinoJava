package ExerciciosLogica.Exercicio04;

public class Cliente {
    private String nome;
    private int idade;

    //Construtores
    public Cliente (String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }

    //Getters e Setters -> Utilizados quando os atributos são private
    //Getter -> lê e retorna o valor de um atributo sem alterá-lo
    public String getNome(){
        return nome;
    }
    public int getIdade(){
        return idade;
    }

    //Setter -> Altera o valor de um atributo recebendo um novo dado
    public void setNome(String nome){
        this.nome = nome;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }

    //Metodo
    public boolean maiorIdade(){
        return idade >= 18;
    }
}
