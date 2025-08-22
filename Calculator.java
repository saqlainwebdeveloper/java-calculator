import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        // Creating a single Scanner object
        Scanner input = new Scanner(System.in);

        // Asking for numbers
        System.out.print("Enter 1st Number: ");
        int num1 = input.nextInt();

        System.out.print("Enter 2nd Number: ");
        int num2 = input.nextInt();

        // Menu for operation selection
        System.out.println("Choose Operation:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        // Getting operation choice
        System.out.print("Your choice: ");
        int choice = input.nextInt();

        // Performing the operation
        switch(choice) {
            case 1:
                System.out.println("Result: " + num1 + " + " + num2 + " = " + (num1 + num2));
                break;
            case 2:
                System.out.println("Result: " + num1 + " - " + num2 + " = " + (num1 - num2));
                break;
            case 3:
                System.out.println("Result: " + num1 + " * " + num2 + " = " + (num1 * num2));
                break;
            case 4:
                if (num2 != 0) {
                    System.out.println("Result: " + num1 + " / " + num2 + " = " + (num1 / num2));
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;
            default:
                System.out.println("Invalid choice.");
                break;
        }

        // Closing the scanner
        input.close();
    }
}