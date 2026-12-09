import java.util.Scanner;
public class electricitybill {
    public static void main(String[] agrs) {
       Scanner sc = new Scanner (System.in);
       System.out.println("Enter units:");
       int units = sc.nextInt();
       double bill;
       if(units<0){
        System.out.println("Invalid units:");
       }
    else if(units<=100){
        bill  = units*1.5;
        System.out.println("Bill: "+bill);
    }
    else if(units<=200){
        bill = units*2.5;
        System.out.println("Bill: "+bill);

    }
    else if(units<=300){
        bill = units*3.5;
        System.out.println("Bill: "+bill);
       }
    else{
        bill = units *5;
        System.out.println("Bill:"+bill);
    }
        
    }

    
}
