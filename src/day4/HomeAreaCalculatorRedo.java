package day4;

import java.util.Scanner;

public class HomeAreaCalculatorRedo {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        HomeAreaCalculatorRedo home = new HomeAreaCalculatorRedo();
        Rectangle kitchen = home.getRoomDimensions();
        Rectangle bathroom = home.getRoomDimensions();
        scanner.close();
        double totalArea = home.calculateArea(kitchen, bathroom);
        System.out.println("The total area is " + totalArea);
    }

    Rectangle getRoomDimensions() {
        System.out.println("Please enter room length ");
        double length = scanner.nextDouble();
        System.out.println("Please enter room width ");
        double width = scanner.nextDouble();
        return new Rectangle(length, width);
    }

    double calculateArea(Rectangle room1, Rectangle room2) {
        return room1.calculateArea() + room2.calculateArea();
    }
}
