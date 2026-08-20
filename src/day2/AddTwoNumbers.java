package day2;

import java.util.Scanner;

public class AddTwoNumbers {
    public static void main(String[] args) {
        boolean response;
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("Please Enter first Num : ");
            int num1 = scanner.nextInt();
            System.out.println("Please Enter second Num : ");
            int num2 = scanner.nextInt();
            int sum = num1 + num2 ;
            System.out.println("the sum is :" +sum);
            System.out.println("Do u Want to continue ? 1-true 2-false");
            response = scanner.nextBoolean();

        }while (response) ;
        scanner.close();
    }
}
