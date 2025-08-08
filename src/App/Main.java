package App;

import entities.Aluno;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int qtdAlunos;
        String nome;
        int idade;
        System.out.print("Quantos alunos serão cadastrados? ");
        qtdAlunos = sc.nextInt();
        double[] notas = new double[3];
        Aluno[] listaAlunos = new Aluno[qtdAlunos];
        for (int i = 0; i < qtdAlunos; i++) {

            sc.nextLine();

            System.out.println("Digite os dados do aluno:");
            System.out.print("Nome: ");
             nome = sc.nextLine();
            System.out.print("Idade: ");
             idade = sc.nextInt();
            System.out.println("Digite as 3 notas do aluno:");
            for (int z = 0; z < 3; z++) {
                System.out.print("Nota " + (z + 1) + ": ");
                 notas[z] = sc.nextDouble();
            }
            Aluno aluno = new Aluno(nome, idade, notas);
            listaAlunos[i] = aluno;
        }


        for (Aluno listaAluno : listaAlunos) {
            System.out.println("___________________________");
            System.out.println("Nome: " + listaAluno.nome);
            System.out.println("Idade: " + listaAluno.idade);
            System.out.printf("Média: %.2f%n", listaAluno.calcularMedia());
            System.out.println("Situação: " + listaAluno.situacao());
            System.out.println("___________________________");
        }
    }
}


