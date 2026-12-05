import java.util.Scanner;
public class swap {
    public static void main(String args[]){
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter number 1 value :");
        int num1 = sc.nextInt();
        System.out.print("Enter numbe 2 value :");
        int num2 = sc.nextInt();
        num1 = num1 + num2;
        num2 = num1-num2;
        num1=num1-num2;
        System.out.println("number 1 :"+num1);
        System.out.println("number 2 :"+num2);
        sc.close();
    }
    
}
