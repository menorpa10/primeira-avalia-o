import java.util.Scanner;

public class media {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];
        
        // Input de notas
        for (int i = 0; i < 8; i++) {
            System.out.printf("Digite a %dª nota: ", i + 1);
            notas[i] = scanner.nextDouble();
        }
        
        // Cálculo das médias bimestrais
        double[] mediasBimestrais = new double[4];
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }
        
        // Cálculo das médias semestrais
        double mediaPrimeiroSemestre = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        double mediaSegundoSemestre = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;
        
        // Cálculo da média final
        double mediaFinal = (mediaPrimeiroSemestre + mediaSegundoSemestre) / 2;
        
        // Apresentação dos resultados
        System.out.println("\nResultados:");
        for (int i = 0; i < 4; i++) {
            System.out.printf("%dº Bimestre: %.2f\n", i + 1, mediasBimestrais[i]);
        }
        System.out.printf("\n1º Semestre: %.2f", mediaPrimeiroSemestre);
        System.out.printf("\n2º Semestre: %.2f", mediaSegundoSemestre);
        System.out.printf("\n\nMédia Final: %.2f\n", mediaFinal);
        
        scanner.close();
    }
}