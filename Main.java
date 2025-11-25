import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("What is the principal?: ");
        double principal =  scanner.nextDouble();
        System.out.print("What is the annual interest rate?: ");
        float annualInterest =  scanner.nextFloat();
        System.out.print("What is the time period(years): ");
        double timePeriodMonths =  12 * scanner.nextInt();
        double monthlyInterestRate = (annualInterest/100)/12;
        double monthlyMortgagePart1 = principal *  (monthlyInterestRate * Math.pow(1 + monthlyInterestRate, timePeriodMonths));
        double monthlyMortgagePart2 = Math.pow((1+monthlyInterestRate), timePeriodMonths) - 1;
        double result = monthlyMortgagePart1/monthlyMortgagePart2;
        result = Math.round(result * 100.0) / 100.0;

        System.out.println("Your monthly mortgage payment is: $" + result);

    }
}