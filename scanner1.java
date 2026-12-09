import java.util.Scanner;
public class scanner1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your favorite color: ");
        String favoriteColor = sc.nextLine();
        System.out.println("Enter your favorite food:");
        String favouritefood= sc.nextLine();
        System.out.println("Enter your favourite number:");
        int favouriteNumber = sc.nextInt();
        System.out.println("Enter your percentage:");
        double percentage = sc.nextDouble();
        System.out.println(favoriteColor);
        System.out.println(favouritefood);
        System.out.println(favouriteNumber);
        System.out.println(percentage);

        sc.close();
    }

    
}
