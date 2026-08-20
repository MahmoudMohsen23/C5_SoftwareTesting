package day1;

import java.util.Scanner;

public class ConditionalStatements {
    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in) ;
//        System.out.println("Please Enter Num To Check : ");
//        int numToCheck=scanner.nextInt() ;
//        if (numToCheck%2==0) {
//            System.out.println("Even");
//        } else {
//            System.out.println("Odd");
//        }
//        scanner.close();

//        Scanner scanner = new Scanner(System.in) ;
//        System.out.println("Please Enter Num To Check : ");
//        int numToCheck=scanner.nextInt() ;
//        if (numToCheck > 0) {
//            System.out.println("Positive");
//        } else if (numToCheck < 0) {
//            System.out.println("Negative");
//        }
//        else {
//            System.out.println("zero");
//        }
//
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Please Enter First Num  : ");
//        int num1 = scanner.nextInt();
//        System.out.println("Please Enter Second Num  : ");
//        int num2 = scanner.nextInt();
//        System.out.println("Please Enter Third Num  : ");
//        int num3 = scanner.nextInt();
//        if (num1 > num2 && num1 > num3) {
//            System.out.println("the first number is the largest");
//        } else if (num2 > num1 && num2 > num3) {
//            System.out.println("the second number is the largest");
//        } else {
//            System.out.println("the third number is the largest");
//        }
//        scanner.close();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Day Number : ");
        int dayNumber = scanner.nextInt();
//        if (dayNumber == 1) {
//            System.out.println("Saturday");
//        } else if (dayNumber == 2) {
//            System.out.println("sunday");
//        } else if (dayNumber == 3) {
//            System.out.println("Monday");
//        } else if (dayNumber == 4) {
//
//            System.out.println("Tuesday");
//        } else if (dayNumber == 5) {
//            System.out.println("wednesday");
//        } else if (dayNumber == 6) {
//            System.out.println("Thursday");
//        } else if (dayNumber == 7) {
//            System.out.println("friday");
//        } else {
//            System.out.println("Invalid day Number");
//        }
//        scanner.close();

        switch (dayNumber) {
            case 1 : System.out.println("Saturday");break;
            case 2 : System.out.println("sunday");break;
            case 3 : System.out.println("monday");break;
            case 4 : System.out.println("tuesday");break;
            case 5 : System.out.println("wednesday");break;
            case 6 : System.out.println("thursday");break;
            case 7 : System.out.println("friday");break;
            default: System.out.println("invalid day number");
        }
    }

}
