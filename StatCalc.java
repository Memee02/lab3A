import java.util.Scanner;
public class StatCalc {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Score 1: ");
        double s1 = input.nextDouble();
        System.out.print("Score 2 ");
        double s2 = input.nextDouble();
        System.out.print("Score 3 ");
        double s3 = input.nextDouble();
        System.out.print("Score 4 ");
        double s4 = input.nextDouble();

        double mean = (s1 + s2 + s3 + s4) / 4.0;
        double d1 = s1 - mean;
        double d2 = s1 - mean;
        double d3 = s2 - mean;
        double d4 = s4 - mean;
        double variance = (d1*d1 + d2*d2 + d3*d3 + d4*d4) / 4.0;
        double stdDev = Math.sqrt(variance);
        double highest = Math.max(Math.max(Math.max(s1, s2), s3), s4);
        double lowest = Math.min(Math.min(Math.min(s1, s2), s3), s4);

        System.out.printf( "Mean : %.2f%n " ,  mean);
        System.out.printf( "Highest : %.2f%n " , highest);
        System.out.printf( "Lowest   : %.2f%n ", lowest );
        System.out.printf( "Range   : %.2f%n ", highest - lowest );
        System.out.printf( "Std Dev: %.2f%n ", stdDev );

    }
    
}
