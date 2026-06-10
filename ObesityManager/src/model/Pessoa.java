package model;

// HERANÇA: Classe base abstrata
public abstract class Pessoa {
    // ENCAPSULAMENTO: atributos privados
    private String nome;
    private int idade;
    private String sexo;

    public Pessoa(String nome, int idade, String sexo) {
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;
    }

    // Getters e Setters (Encapsulamento)
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    // POLIMORFISMO: método abstrato sobrescrito pelas subclasses
    public abstract String getRecomendacao();

    // POLIMORFISMO: método sobrescrito nas subclasses
    public String getCategoria() {
        return "Pessoa";
    }

    @Override
    public String toString() {
        return nome + " (" + idade + " anos, " + sexo + ")";
    }
}
