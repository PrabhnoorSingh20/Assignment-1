//Question 3
import java.util.Scanner;
public class third {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your first number: ");
        int m1 = sc.nextInt();
        System.out.print("Enter your second number: ");
        int m2 = sc.nextInt();
        for(int i=m1; i<=m2; i++){
            int count = 0;
            for(int j = 1; j<=i; j++){
                if(i%j==0){
                    count++;
                }
            }
            if(count == 2){
                System.out.println(i);
            }
        }
        sc.close();
    }

}
