//Question 5
import java.util.Scanner;

public class five {

    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int start = sc.nextInt();
        int end = sc.nextInt();

        for (int i = start; i <= end; i++) {
            int num = i;
            int sum = 0;

            while (num > 0) {
                int digit = num % 10;
                sum = sum + factorial(digit);
                num = num / 10;
            }

            
            if (i == 0) {
                sum = 1;
            }

            if (sum == i) {
                System.out.println(i);
            }
        }
        sc.close();
    }
}