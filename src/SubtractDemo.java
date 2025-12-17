//Q6. Write a program to overload subtract method with various parameters in a class in Java.
// Write the driver class to use the different subtract methods using object.

class Subtraction {
    int subtract(int a, int b) {
        return a - b;
    }
    int subtract(int a, int b, int c) {
        return a - b - c;
    }
    double subtract(double a, double b) {
        return a - b;
    }
}
public class SubtractDemo {
    public static void main(String[] args) {
        Subtraction obj = new Subtraction();
        System.out.println("Subtraction of two integers: " + obj.subtract(70, 40));
        System.out.println("Subtraction of three integers: " + obj.subtract(50, 20, 10));
        System.out.println("Subtraction of two double values: " + obj.subtract(17.5, 5.5));
    }
}