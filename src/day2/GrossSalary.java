package day2;

import java.util.Scanner;

public class GrossSalary {
    public static void main(String[] args) {
        // what we have
        int rate = 15;
        int maxWeeklyHours = 40;

        // what we need
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Working Hours : ");
        double workingHours = scanner.nextDouble();

        // validation
        while (workingHours > maxWeeklyHours) {
            System.out.println("please enter value between 1 to 40 ");
            workingHours = scanner.nextDouble();
        }

        scanner.close();
        // calculations
        double grossSalary = workingHours * rate;
        System.out.println("the gross salary is " + grossSalary + "$");
    }
}
