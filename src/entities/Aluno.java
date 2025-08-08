package entities;

public class Aluno  {
    public String nome;
    public int idade;
    public double[] notas;

    public Aluno(String nome, int idade, double[] notas) {
        this.nome = nome;
        this.idade = idade;
        this.notas = notas;
    }
    public double calcularMedia() {
        double media;
        media = (notas[0] + notas[1] + notas[2]) / 3.0;
        return media;
    }
    public String situacao() {
        double media = calcularMedia();
        if (media >= 7.0) {
            return "Aprovado";
        } else if (media >= 5.0) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }

    }
}
