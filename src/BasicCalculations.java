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