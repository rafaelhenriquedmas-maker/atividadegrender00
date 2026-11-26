import java.util.Scanner;

public class MainTriangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TrianguloRetangulo triangulo = new TrianguloRetangulo();

        System.out.print("Digite o valor do cateto 1 (base): ");
        double c1 = scanner.nextDouble();

        System.out.print("Digite o valor do cateto 2 (altura): ");
        double c2 = scanner.nextDouble();

        if (c1 <= 0 || c2 <= 0) {
            System.out.println("As medidas dos catetos devem ser maiores que zero.");
            scanner.close();
            return;
        }

        double hipotenusa = triangulo.CalculaHipotenusa(c1, c2);
        double area = triangulo.CalculaArea(c1, c2);

        System.out.printf("Hipotenusa (h) = %.2f%n", hipotenusa);
        System.out.printf("Area do triangulo = %.2f%n", area);

        scanner.close();
    }
}