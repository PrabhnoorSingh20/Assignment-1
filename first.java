//Question 1
import java.util.Scanner;;
public class first {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number: ");
        int a = sc.nextInt();
        for(int i=0; i<=a; i++){
            if(i%2==0){
                System.out.println(i + "-> Even");
            }
            if(i%2!=0){
                System.out.println(i + "-> Odd");
            }
        }
        sc.close();
        
    }
    
}
