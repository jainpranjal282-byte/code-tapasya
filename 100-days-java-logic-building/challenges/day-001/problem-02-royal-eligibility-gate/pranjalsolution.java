import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int registrationNumber = scanner.nextInt();
        int lowerLimit = scanner.nextInt();
        int upperLimit = scanner.nextInt();

        if( lowerLimit <= registrationNumber && registrationNumber <= upperLimit){
          System.out.println("ELIGIBLE");
        }else if ( upperLimit < registrationNumber){
          System.out.println("ABOVE_RANGE");
        
        }else 
          System.out.println("BELOW_RANGE");

        scanner.close();
    }
}
