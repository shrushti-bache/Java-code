import java.util.Scanner;
public class Primeno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int limit = (int) Math.sqrt(number);
        int i;
        if (number <= 1) {
            System.out.println("not a prime number");
                }
        for (i = 2; i <= limit; i++) {
            if (number % i == 0) {
             break;
            }
        
        if (i <= limit) {
            System.out.println("not a prime number");
        } else {
            System.out.println("prime number");
        }
        sc.close();
    }
  }
}