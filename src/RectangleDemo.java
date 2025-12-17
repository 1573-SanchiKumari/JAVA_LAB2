//Q4. Write a program in Java to create a class Rectangle having data members length and breadth and
// three methods called read, calculate and display to read the values of length and breadth,
// calculate the area and perimeter of the rectangle and display the result   respectively.

import java.util.Scanner;
class Rectangle {
    double length;
    double breadth;
    void read() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of rectangle: ");
        length = sc.nextDouble();
        System.out.print("Enter breadth of rectangle: ");
        breadth = sc.nextDouble();
    }
    void calculate() {
        double area = length * breadth;
        double perimeter = 2 * (length + breadth);

        display(area, perimeter);
    }
    void display(double area, double perimeter) {
        System.out.println("Area of Rectangle = " + area);
        System.out.println("Perimeter of Rectangle = " + perimeter);
    }
}
public class RectangleDemo {
    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.read();
        r.calculate();
    }
}