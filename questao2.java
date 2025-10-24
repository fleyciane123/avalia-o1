import java.util.Scanner;

public class questao2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double celsius, fahrenheit, kelvin;

        System.out.println("=== CONVERSOR DE TEMPERATURA ===");
        System.out.print("Digite a temperatura em Celsius (°C): ");
        celsius = scanner.nextDouble();

        // Fórmulas de conversão
        fahrenheit = (celsius * 9 / 5) + 32;
        kelvin = celsius + 273.15;

        // Exibição dos resultados formatados
        System.out.println("\n=== RESULTADOS ===");
        System.out.printf("Temperatura em Celsius: %.2f °C\n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.2f °F\n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K\n", kelvin);

        scanner.close();
    }
}
