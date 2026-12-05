import java.util.*;
public class time {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total number of seconds: ");
        int seconds = sc.nextInt();
            int hrs = seconds/(60*60);
            seconds %=60*60;
            int min = seconds/60;
            seconds%=60;
            
            System.out.print("hours :"+hrs + " minutes :"+min + " seconds :"+seconds);
        sc.close();
    }
}
