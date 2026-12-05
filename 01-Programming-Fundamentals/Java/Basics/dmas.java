
import java.util.Scanner;
public class dmas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();
        int addition = num1 + num2;
        int subtraction = num1 - num2;
        int multiplication = num1 * num2;
        double division = (double) num1 / num2;

        System.out.println("The sum of " + num1 + " and " + num2 + " is: " + addition);
        System.out.println("The difference of " + num1 + " and " + num2 + " is: " + subtraction);
        System.out.println("The product of " + num1 + " and " + num2 + " is: " + multiplication);
        System.out.println("The quotient of " + num1 + " and " + num2 + " is: " + division);
        scanner.close();
    }
    
}
