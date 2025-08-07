package entities;

public class Aluno {
    public String nome;
    public int idade;
    public double[] notas = new double[3];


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
