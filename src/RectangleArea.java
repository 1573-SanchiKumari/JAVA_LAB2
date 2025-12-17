//Q7. Write a program in java using constructor overloading concept to calculate the area
// of a rectangle having data member as length and breadth. Use default constructor to
// initialize the value of the data member to zero and parameterized constructor to initialize
// the value of data member according to the user input.

import java.util.Scanner;
class Rect {
    int length;
    int breadth;
    Rect() {
        length = 0;
        breadth = 0;
    }
    Rect(int l, int b) {
        length = l;
        breadth = b;
    }
    int area() {
        return length * breadth;
    }
}
public class RectangleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Rect r1 = new Rect();
        System.out.println("Area using default constructor: " + r1.area());
        System.out.print("Enter length: ");
        int l = sc.nextInt();
        System.out.print("Enter breadth: ");
        int b = sc.nextInt();
        Rect r2 = new Rect(l, b);
        System.out.println("Area using parameterized constructor: " + r2.area());
        sc.close();
    }
}