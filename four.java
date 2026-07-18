//Question 4
import java.util.Scanner;
public class four {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        

        for(int i=0; i<5; i++){
            System.out.print("Enter your number: ");
            int b = sc.nextInt();
            if(b>27){
                System.out.println("Too high");
            }
            if(b<27){
                System.out.println("Too Low");
            }
            if(b==27){
                System.out.println("Congratulations!");
                break;
            }
        }
        sc.close();
    }
    
}
