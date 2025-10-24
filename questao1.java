import java.util.Scanner;

public class questao1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] notas = new double[8];
        double[] mediasBimestrais = new double[4];
        double media1Semestre, media2Semestre, mediaFinal;

        System.out.println("=== SISTEMA ESCOLAR ===");
        System.out.println("Digite as 8 notas anuais do aluno:");

        // Entrada das 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();

            // Validação para garantir notas entre 0 e 10
            while (notas[i] < 0 || notas[i] > 10) {
                System.out.print("Nota inválida! Digite novamente (0 a 10): ");
                notas[i] = scanner.nextDouble();
            }
        }

        // Cálculo das médias bimestrais (cada bimestre = 2 notas)
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        // Cálculo das médias semestrais
        media1Semestre = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        media2Semestre = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        // Cálculo da média final
        mediaFinal = (media1Semestre + media2Semestre) / 2;

        // Exibição dos resultados
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Práticas\n");
        System.out.printf("1º Bimestre: %.1f\n", mediasBimestrais[0]);
        System.out.printf("2º Bimestre: %.1f\n", mediasBimestrais[1]);
        System.out.printf("1º Semestre: %.1f\n", media1Semestre);
        System.out.println("----------------------");
        System.out.printf("3º Bimestre: %.1f\n", mediasBimestrais[2]);
        System.out.printf("4º Bimestre: %.1f\n", mediasBimestrais[3]);
        System.out.printf("2º Semestre: %.1f\n", media2Semestre);
        System.out.println("----------------------");
        System.out.printf("Média Final: %.1f\n", mediaFinal);

        scanner.close();
    }
}
