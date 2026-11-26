import java.util.Scanner;

public class MainEquacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Equacao eq = new Equacao();

        System.out.print("Digite o valor de a: ");
        double a = scanner.nextDouble();

        System.out.print("Digite o valor de b: ");
        double b = scanner.nextDouble();

        System.out.print("Digite o valor de c: ");
        double c = scanner.nextDouble();

        if (a == 0) {
            System.out.println("Nao e uma equacao do segundo grau (a deve ser diferente de 0).");
            scanner.close();
            return;
        }

        double delta = eq.calculaDelta(a, b, c);
        System.out.printf("Delta = %.2f%n", delta);

        if (delta < 0) {
            System.out.println("A equacao nao possui raizes reais.");
        } else if (delta == 0) {
            double raizUnica = eq.calculaX1();
            System.out.printf("A equacao possui apenas 1 raiz real: x1 = %.2f%n", raizUnica);
        } else {
            double raiz1 = eq.calculaX1();
            double raiz2 = eq.calculaX2();
            System.out.printf("A equacao possui 2 raizes reais: x1 = %.2f e x2 = %.2f%n", raiz1, raiz2);
        }

        scanner.close();
    }
}