import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
       try (Scanner scanner = new Scanner(System.in)){
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        System.out.println("\n Results:");
        System.out.println("Sum: " + add(num1, num2));
        System.out.println("Difference: " + subtract(num1, num2));
        System.out.println("Product: " + multiply(num1, num2));

        if (num2 == 0) {
            System.out.println("Division by zero is not allowed.");
        } else {
            System.out.println("Quotient: " + divide(num1, num2));
        }
    }
     
 }
    public static int add(int a, int b) {
        return a + b;
    }
    public static int subtract(int a, int b) {
        return a - b;
    }
    public static int multiply(int a, int b) {
        return a * b;
    }   
    public static int divide(int a, int b) {
        return a / b;
    }
}
