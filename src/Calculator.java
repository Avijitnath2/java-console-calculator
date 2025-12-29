import java.util.InputMismatchException;
import java.util.Scanner;

class Basic_calculations {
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
                System.out.print("Enter a number: ");
                choice = sc.nextInt();

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter an integer value.\n");
                sc.next();
                continue;
            }
            
            switch (choice){
                case 1:
                    System.out.print("Enter the first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter the second number: ");
                    num2 = sc.nextDouble();
                    result = Basic_calculations.summation(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                case 2:
                    System.out.print("Enter the first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter the second number: ");
                    num2 = sc.nextDouble();
                    result = Basic_calculations.subtraction(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                case 3:
                    System.out.print("Enter the first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter the second number: ");
                    num2 = sc.nextDouble();
                    result = Basic_calculations.multiplication(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                case 4:
                    System.out.print("Enter the first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter the second number: ");
                    num2 = sc.nextDouble();
                    if (num2 == 0){
                        System.out.println("Division by zero not possible.");
                    }
                    else{
                        result = Basic_calculations.division(num1, num2);
                        System.out.println("Result: " + result);
                    }
                    break;
                case 5:
                    System.out.print("Enter the first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter the second number: ");
                    num2 = sc.nextDouble();
                    if (num2 == 0){
                        System.out.println("Modulo by zero not possible.");
                    }
                    else{
                        result = Basic_calculations.modulo(num1, num2);
                        System.out.println("Result: " + result);
                    }
                    break;
                case 6:
                    System.out.println("Calculator Shutting Down...\n");
                    sc.close();
                    break;
                default:
                    System.out.println("Bogus Mode!\n");
            }

        }while (choice != 6);
        
    }
}
