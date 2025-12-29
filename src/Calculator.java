import java.util.InputMismatchException;
import java.util.Scanner;

class BasicCalculations {
    static double getValue(Scanner sc, String message) {
        while (true) {
            try {
                System.out.print(message);
                return sc.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a numeric value.");
                sc.next();
            }
        }
    }
    static double summation(double num1, double num2){
        return (num1 + num2);
    }
    static double subtraction(double num1, double num2){
        return (num1 - num2);
    }
    static double multiplication(double num1, double num2){
        return (num1 * num2);
    }
    static double division(double num1, double num2){
        return (num1 / num2);
    }
    static double modulo(double num1, double num2){
        return (num1 % num2);
    }
}


public class Calculator {
    
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        double num1, num2, result;
        System.out.println("\nCalculator started here!\n");
        int choice = 0;
        do{
            System.out.println("\nPlease select the mode of calculation you want to perform: ");
            System.out.println("Mode:- ");
            System.out.println("1. Summation (+)");
            System.out.println("2. Substraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Modulo (%)");
            System.out.println("6. Exit\n\n");
            try {
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a numeric value.\n");
                sc.next();
                continue;
            }
            
            switch (choice){
                case 1:
                    num1 = BasicCalculations.getValue(sc,"Enter the first number: ");
                    num2 = BasicCalculations.getValue(sc,"Enter the second number: ");
                    result = BasicCalculations.summation(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                case 2:
                    num1 = BasicCalculations.getValue(sc,"Enter the first number: ");
                    num2 = BasicCalculations.getValue(sc,"Enter the second number: ");
                    result = BasicCalculations.subtraction(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                case 3:
                    num1 = BasicCalculations.getValue(sc,"Enter the first number: ");
                    num2 = BasicCalculations.getValue(sc,"Enter the second number: ");
                    result = BasicCalculations.multiplication(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                case 4:
                    num1 = BasicCalculations.getValue(sc,"Enter the first number: ");
                    num2 = BasicCalculations.getValue(sc,"Enter the second number: ");
                    if (num2 == 0){
                        System.out.println("Division by zero not possible.");
                    }
                    else{
                        result = BasicCalculations.division(num1, num2);
                        System.out.println("Result: " + result);
                    }
                    break;
                case 5:
                    num1 = BasicCalculations.getValue(sc,"Enter the first number: ");
                    num2 = BasicCalculations.getValue(sc,"Enter the second number: ");
                    if (num2 == 0){
                        System.out.println("Modulo by zero not possible.");
                    }
                    else{
                        result = BasicCalculations.modulo(num1, num2);
                        System.out.println("Result: " + result);
                    }
                    break;
                case 6:
                    System.out.println("Calculator Shutting Down...\n");
                    break;
                default:
                    System.out.println("Bogus Mode!\n");
            }

        }while (choice != 6);
        sc.close();
    }
}
