import java.util.Scanner;

public class LoanCalc {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter loan amount($): ");
        double principle = input.nextDouble();
        System.out.print("Enter annual interest(%) ");
        double annualRate = input.nextDouble();
        System.out.print("Enter loan term (years) ");
        int loanTerm = input.nextInt();


        double months = loanTerm *12;
        double monthlyRate = annualRate / 1200.0;
        double power = Math.pow(1 + monthlyRate, months);
        double monthlyPayment = principle * monthlyRate * power / (power - 1);
        double totalPaid = monthlyPayment * months;
        double totalInterest = totalPaid - principle;

        System.out.printf( "======= Loan Summary ========%n");

        System.out.printf( "Principal : %.2f%n " , principle );
        System.out.printf( "Annual Rate : %.2f%%%n " , annualRate);
        System.out.printf( "Term  : %d years( %d months )%n",loanTerm, loanTerm* 12);
        System.out.printf( "Monthly Payment : $%.2f%n ", monthlyPayment );
        System.out.printf( "Total Paid : $%.2f%n ", totalPaid );
        System.out.printf( "Total Interest : $%.2f%n ", totalInterest );
        System.out.printf( "============================%n");


    }
}
