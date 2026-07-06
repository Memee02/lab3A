import java.util.Scanner;
public class MathToolkit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double a = input.nextDouble();
        System.out.print("Enter second number: ");
        double b = input.nextDouble();

        System.out.printf("abs(a) = %.2f%n", Math.abs(a));
        System.out.printf("abs(b) = %.2f%n", Math.abs(b));
        System.out.printf("max(a, b) = %.2f%n", Math.max(a, b));
        System.out.printf("min(a, b) = %.2f%n", Math.min(a, b));
        System.out.printf("sqrt(b) = %.2f%n", Math.sqrt(b));
        System.out.printf("floor(a) = %.2f%n", Math.floor(a));
        System.out.printf("ceil(a) = %.2f%n", Math.ceil(a));
        System.out.printf("round(b) = %d%n", Math.round(b));        
    }

}
