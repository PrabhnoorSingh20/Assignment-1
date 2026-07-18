//Question 2
import java.util.Scanner;
public class second {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number: ");
        int a = sc.nextInt();
        for(int i=0; i<=10; i++){
            System.out.println(a + "X" + i + "=" + a*i);
        }
        sc.close();
    }

    
}
