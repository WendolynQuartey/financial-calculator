package com.pluralsight;
import java.util.Scanner;

public class FinancialCalculators {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("These are your choices: ");
        System.out.println("(M)ortgage\n(FV)Future Value\n(PV)Present Value");
        System.out.print("Which calculator would you like to use?");
        String calculatorChoice = scanner.nextLine().trim();

        switch (calculatorChoice) {
            case "M":
                System.out.print("\nWhat is the total amount of your loan? $");
                double principal = scanner.nextDouble();
                System.out.print("\nHow many years are you paying off this loan? ");
                int loanLength = scanner.nextInt();
                System.out.print("\nWhat is the interest rate of this loan? ");
                double interestRate = scanner.nextDouble();
                System.out.println(mortgageCalc(interestRate, loanLength, principal));
                break;
            case "FV":
                System.out.println("FV");
                break;
            case "PV":
                System.out.println("PV");
                break;
            default:
                System.out.println("The option is not available!");
        }

        scanner.close();

    }
    // M = P × (i * (1 + i)^n / ( (1 + i)^n ) - 1)
    public static String mortgageCalc(double interestRate, int loanLength, double principal){
        double monthlyInterestRate = (interestRate / 100) / 12;
        double monthlyLoanLength =  loanLength * 12;
        double monthlyPayment = principal * (monthlyInterestRate / (1 - Math.pow((1 + monthlyInterestRate), -monthlyLoanLength)));
        double totalInterest = (monthlyPayment * monthlyLoanLength) - principal;
        return String.format("You will be paying $%.2f/mo with a total of $%.2f", monthlyPayment , totalInterest);
    }

}
