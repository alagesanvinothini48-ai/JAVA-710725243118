import java.util.Scanner;
public class nestedif {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your marks: ");
        int marks = sc.nextInt();
        if(marks>=50){
            System.out.println("you are pass:");
            if(marks>=90){
                System.out.println(" You pass with  distinction:");
            }else{
                System.out.println("you are pass not distinction:");
            }
        }else{
            System.out.println("you are fail:");
        }
        sc.close();
    }
    
}
