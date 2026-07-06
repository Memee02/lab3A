import java.util.Scanner;
public class TriangleCalc {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter side a: ");
        double a = input.nextDouble();
        System.out.print("Enter side b ");
        double b = input.nextDouble();
        System.out.print("Enter side c ");
        double c = input.nextDouble();
        double perimeter = a + b + c ;
        double s = perimeter/2.0;
        double area = Math.sqrt(s*(s-a)*(s-b)*(s-c));
        double longest = Math.max(Math.max(a, b), c);
        double shortest = Math.min(Math.min(a, b), c);

        System.out.printf( "perimeter : %.2f%n " ,  perimeter);
        System.out.printf( "Area : %.2f%n " , area);
        System.out.printf( "Longest side  : %.2f%n ", longest );
        System.out.printf( "Shortest side : %.2f%n ", shortest );

    }
    
}
