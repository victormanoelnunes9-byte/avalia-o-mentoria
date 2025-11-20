import java.util.Scanner;
import java.text.DecimalFormat;

public class atividade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00"); // Formato com 2 casas decimais
        double[] notas = new double[8]; // Array para armazenar as 8 notas
        double mediaBimestre1, mediaBimestre2, mediaBimestre3, mediaBimestre4;
        double mediaSemestre1, mediaSemestre2, mediaFinal;

        // Entrada das notas
        System.out.println("Digite as 8 notas do aluno:");
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        // Cálculo das médias bimestrais
        mediaBimestre1 = (notas[0] + notas[1]) / 2; // 1º Bimestre
        mediaBimestre2 = (notas[2] + notas[3]) / 2; // 2º Bimestre
        mediaBimestre3 = (notas[4] + notas[5]) / 2; // 3º Bimestre
        mediaBimestre4 = (notas[6] + notas[7]) / 2; // 4º Bimestre

        // Cálculo das médias semestrais
        mediaSemestre1 = (mediaBimestre1 + mediaBimestre2) / 2;
        mediaSemestre2 = (mediaBimestre3 + mediaBimestre4) / 2;

        // Cálculo da média final (média de todas as 8 notas)
        mediaFinal = 0;
        for (int i = 0; i < 8; i++) {
            mediaFinal += notas[i];
        }
        mediaFinal /= 8;

        // Exibição dos resultados
        System.out.println("\n------ Boletim Escolar ------");
        System.out.println("Práticas:");
        System.out.println("1º Bimestre: " + df.format(mediaBimestre1));
        System.out.println("2º Bimestre: " + df.format(mediaBimestre2));
        System.out.println("1º Semestre: " + df.format(mediaSemestre1));
        System.out.println("----------------------");
        System.out.println("3º Bimestre: " + df.format(mediaBimestre3));
        System.out.println("4º Bimestre: " + df.format(mediaBimestre4));
        System.out.println("2º Semestre: " + df.format(mediaSemestre2));
        System.out.println("----------------------");
        System.out.println("Média Final: " + df.format(mediaFinal));

        scanner.close();
    }
}
