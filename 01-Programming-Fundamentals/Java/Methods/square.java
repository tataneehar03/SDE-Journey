import java.util.Scanner;   
public class square {
    public static double sq(int number) {
        return number * number;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        System.out.println("The square of " + number + " is: " + sq(number));
        scanner.close();
    }
    
}
