package day4;

public class Rectangle {
    protected double length;
    private double width;
    private static int counter;

    public Rectangle() {
        counter++;
    }

    public Rectangle(double length, double width) {
        System.out.println("This is parameteried Constructor");
        this.length=length;
        this.width=width;
        counter++;
    }

    public static int getCounter() {
        return counter;
    }

    public static void setCounter(int counter) {
        Rectangle.counter = counter;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public double calculateArea() {
        return length * width;
    }

    public double calculatePerimeter() {
        return length * 2 + width * 2;
    }
}
