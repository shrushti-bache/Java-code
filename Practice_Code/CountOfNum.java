import java.util.Scanner;
//good question
public class CountOfNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int positive_count = 0;
        int negative_count = 0;
        int zero_count = 0;

        System.out.println("How many numbers you want to enter");
        int n = sc.nextInt();

        // want to create an array and store value in it
        int[] numbers = new int[n];

        for (int i =1; i<n; i++) {
            System.out.println("enter number " + i);
            numbers[i] = sc.nextInt();

            if (numbers[i] > 0) {
                positive_count++;
            } else if (numbers[i] < 0) {
                negative_count++;
            } else {
                zero_count++;
            }
            System.out.println("numbers are" + numbers[i]);
        }
        System.out.println("number of posi integers" + positive_count);
        System.out.println("number of zero integers" + zero_count);
        System.out.println("number of negi integers" + negative_count);
        sc.close();

    }
}
