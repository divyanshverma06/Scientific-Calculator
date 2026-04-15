import java.util.Scanner;

class Calculator {

    double add(double a, double b) {
        return a + b;
    }

    double subtract(double a, double b) {
        return a - b;
    }

    double multiply(double a, double b) {
        return a * b;
    }

    double divide(double a, double b) {
        try {
            if (b == 0) {
                throw new ArithmeticException();
            }
            return a / b;
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero");
            return 0;
        }
    }

    double sqrt(double a) {
        return Math.sqrt(a);
    }

    double power(double a, double b) {
        return Math.pow(a, b);
    }

    // Trigonometric Functions (input in degrees)
    double sin(double degree) {
        return Math.sin(Math.toRadians(degree));
    }

    double cos(double degree) {
        return Math.cos(Math.toRadians(degree));
    }

    double tan(double degree) {
        return Math.tan(Math.toRadians(degree));
    }
}

public class Scientific_Calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();
        int choice;

        do {
            System.out.println("\n===== SCIENTIFIC CALCULATOR =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Square Root");
            System.out.println("6. Power");
            System.out.println("7. Sin");
            System.out.println("8. Cos");
            System.out.println("9. Tan");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            double num1, num2;

            switch (choice) {

                case 1:
                    System.out.print("Enter two numbers: ");
                    num1 = sc.nextDouble();
                    num2 = sc.nextDouble();
                    System.out.println("Result: " + calc.add(num1, num2));
                    break;

                case 2:
                    System.out.print("Enter two numbers: ");
                    num1 = sc.nextDouble();
                    num2 = sc.nextDouble();
                    System.out.println("Result: " + calc.subtract(num1, num2));
                    break;

                case 3:
                    System.out.print("Enter two numbers: ");
                    num1 = sc.nextDouble();
                    num2 = sc.nextDouble();
                    System.out.println("Result: " + calc.multiply(num1, num2));
                    break;

                case 4:
                    System.out.print("Enter two numbers: ");
                    num1 = sc.nextDouble();
                    num2 = sc.nextDouble();
                    System.out.println("Result: " + calc.divide(num1, num2));
                    break;

                case 5:
                    System.out.print("Enter a number: ");
                    num1 = sc.nextDouble();
                    System.out.println("Result: " + calc.sqrt(num1));
                    break;

                case 6:
                    System.out.print("Enter base and exponent: ");
                    num1 = sc.nextDouble();
                    num2 = sc.nextDouble();
                    System.out.println("Result: " + calc.power(num1, num2));
                    break;

                case 7:
                    System.out.print("Enter angle in degrees: ");
                    num1 = sc.nextDouble();
                    System.out.println("Result: " + calc.sin(num1));
                    break;

                case 8:
                    System.out.print("Enter angle in degrees: ");
                    num1 = sc.nextDouble();
                    System.out.println("Result: " + calc.cos(num1));
                    break;

                case 9:
                    System.out.print("Enter angle in degrees: ");
                    num1 = sc.nextDouble();
                    System.out.println("Result: " + calc.tan(num1));
                    break;

                case 0:
                    System.out.println("Calculator Closed.");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}