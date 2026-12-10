import java.util.Scanner;
public class menudowhile {
    public static void main(String[] agrs){
    Scanner sc = new Scanner(System.in);
    int choice;

      do{
        System.out.println("--Menu--") ;
        System.out.println("Home"); 
        System.out.println("Profile");  
        System.out.println("Settings");
        System.out.println("Exit");
        
        choice = sc.nextInt();
      }while (choice !=0);
      System.out.println("Program exited");
      sc.close();
      }
    }
