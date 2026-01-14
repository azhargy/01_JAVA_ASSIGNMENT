import java.util.Scanner;

public class CircleCalculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        double pi = 3.14159;
        double circumference = 2 * pi * radius;
        double area = pi * radius * radius;

        System.out.println("Circumference = " + circumference);
        System.out.println("Area = " + area);
    }
}
