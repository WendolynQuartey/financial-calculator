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
                System.out.print("\nWhat is your deposit? $");
                double deposit = scanner.nextDouble();
                System.out.print("\nHow much interest are you earning? ");
                double interest = scanner.nextDouble();
                System.out.print("\nHow many years will you let your deposit mature? ");
                int maturityLength = scanner.nextInt();
                System.out.println(futureValueCalc(interest, maturityLength, deposit));
                break;
            case "PV":
                System.out.print("\nHow much are you willing to pay monthly? $");
                double monthlyPayout = scanner.nextDouble();
                System.out.print("\nHow much interest do you expect to earn? ");
                double expectedInterestRate = scanner.nextDouble();
                System.out.println("\nHow many years do you want your annuity to fund itself? ");
                int yearsToPayout = scanner.nextInt();
                System.out.println(presentValueCalc(expectedInterestRate, yearsToPayout, monthlyPayout));
                break;
            default:
                System.out.println("The option is not available!");
        }

        scanner.close();

    }

    // M = P × (i / 1-(1+i)^n)
    public static String mortgageCalc(double interest, int loanLength, double principal){
        double monthlyInterest = (interest / 100) / 12;
        double monthlyLoanLength =  loanLength * 12;
        double monthlyPayment = principal * (monthlyInterest / (1 - Math.pow((1 + monthlyInterest), -monthlyLoanLength)));
        double totalInterest = (monthlyPayment * monthlyLoanLength) - principal;
        return String.format("You will be paying $%.2f/mo with a total interest of $%.2f", monthlyPayment , totalInterest);
    }

    // FV = P(1 + r/365)^(365 * t)
    public static String futureValueCalc(double interestRate, int maturityLength, double deposit){
        interestRate /= 100;
        double futureValue = deposit * Math.pow((1 + (interestRate / 365)), (365 * maturityLength));
        double totalInterest = futureValue - deposit;
        return String.format("Your ending balance will be $%.2f and you would have earned $%.2f in interest", futureValue, totalInterest);
    }

    // PV = M * (1-(1+i)^-n/i)
    public static String presentValueCalc(double expectedInterestRate, int yearsToPayout, double monthlyPayout){
        expectedInterestRate = (expectedInterestRate / 12) / 100;
        yearsToPayout *= 12;
        double presentValue = monthlyPayout * ((1 - (Math.pow((1 + expectedInterestRate),-yearsToPayout)))/ expectedInterestRate);
        return String.format("Your would need to invest $%.2f today to fund your annuity", presentValue);
    }

}
