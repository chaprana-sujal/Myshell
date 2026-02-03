
import java.util.Scanner;

public class Myshell {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         String str;
        
        do { 
          System.out.print("$ ");
          str = sc.nextLine();
          String[] parts = str.split(" ");
          

          }
          
         while(!str.equals("exit"));
        
        
    }
    
}
