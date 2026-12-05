import java.util.Scanner;

public class sub {
    public static int subtractNumbers(int a, int b) {
        return a - b;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number 1 value :");
        int num1 = sc.nextInt();
        System.out.print("Enter number 2 value :");
        int num2 = sc.nextInt();
        System.out.println("The difference of " + num1 + " and " + num2 + " is: " + subtractNumbers(num1, num2));
        sc.close();
    }
}
