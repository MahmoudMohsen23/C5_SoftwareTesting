package day4;

public class HomeAreaCalculator {
    public static void main(String[] args) {
        Rectangle room1 = new Rectangle();
        System.out.println(Rectangle.getCounter());
//        room1.setLength(20);
//        room1.setWidth(10);

        double areaOfRoom1 = room1.calculateArea();
        System.out.println("The Area of room 1 is " + areaOfRoom1);

        Rectangle room2 = new Rectangle(30,15);
        System.out.println(Rectangle.getCounter());

//        room2.setLength(10);
//        room2.setWidth(5);
        double areaOfRoom2 = room2.calculateArea();
        System.out.println("The Area of room 2 is " + areaOfRoom2);
        System.out.println("The total are " + (areaOfRoom1 + areaOfRoom2));
    }
}
