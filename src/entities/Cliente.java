package entities;

public class Cliente {
    private String nome;
    private int idade, quantidadeDeIngressos, tipoDeIngresso;

    public Cliente(String nome, int idade, int quantidadeDeIngressos, int tipoDeIngresso) {
        this.nome = nome;
        this.idade = idade;
        this.quantidadeDeIngressos = quantidadeDeIngressos;
        this.tipoDeIngresso = tipoDeIngresso;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setQuantidadeDeIngressos(int quantidadeDeIngressos) {
        this.quantidadeDeIngressos = quantidadeDeIngressos;
    }

    public void setTipoDeIngresso(int tipoDeIngresso) {
        this.tipoDeIngresso = tipoDeIngresso;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public int getQuantidadeDeIngressos() {
        return quantidadeDeIngressos;
    }

    public int getTipoDeIngresso() {
        return tipoDeIngresso;
    }

}



