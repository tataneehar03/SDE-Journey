import java.util.Scanner;
public class add {
    public static int addNumbers(int a, int b) {
        return a + b;
    }
    public static void main(String args[]){
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter number 1 value :");
        int num1 = sc.nextInt();
        System.out.print("Enter numbe 2 value :");
        int num2 = sc.nextInt();
        System.out.println("The sum of " + num1 + " and " + num2 + " is: " + addNumbers(num1, num2));
        sc.close();
    }
    
}
