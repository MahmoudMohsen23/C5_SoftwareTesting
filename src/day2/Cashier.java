package day2;

import java.util.Scanner;

public class Cashier {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter number of items : ");
        int numOfItems = scanner.nextInt();
        double total = 0 ;
        for (int i = 0; i < numOfItems ; i++) {
            System.out.println("please enter the price of item" +i);
            double price = scanner.nextDouble();
            total+=price;

        }
        scanner.close();
        System.out.println("the total price = " + total);
    }
}
