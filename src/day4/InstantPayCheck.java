package day4;

import java.util.Scanner;

public class InstantPayCheck {
    static double requiredSalary = 20000;
    static double requiredCreditScore = 500;
    static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {

        double salary = getEmployeeSalary();
        double creditScore = getEmployeeCreditScore();
        boolean qualified = isQualified(salary, creditScore);
        notifyUser(qualified);
        scanner.close();

    }

//    static void getEmployeeInfo() {
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Enter Your Salary ");
//        double salary = scanner.nextDouble();
//        System.out.println("Enter Your Credit Score ");
//        scanner.close();
//    }

    static double getEmployeeSalary() {
        System.out.println("Enter Your Salary ");
//        double salary = scanner.nextDouble();
//        return salary;
        return scanner.nextDouble();
    }

    static double getEmployeeCreditScore() {
        System.out.println("Enter Your CreditScore ");
//        double creditScore = scanner.nextDouble();
//        return creditScore;
        return scanner.nextDouble();
    }

    static boolean isQualified(double salary, double creditScore) {
        if (salary >= requiredSalary && creditScore >= requiredCreditScore) {
            return true;
        } else {
            return false;
        }
    }

    static void notifyUser(boolean qualified) {
        if (qualified) {
            System.out.println("Congrats, You Are Qualified For The Loan");
        } else {
            System.out.println("Sorry, You Aren't Qualified For The Loan");
        }
    }
}
