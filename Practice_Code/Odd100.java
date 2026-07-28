public class Odd100 {
    public static void main(String[] args) {
        System.out.println("even numbers are");
        int i;
        for (i = 0; i <= 100; i++) {
            if (i % 2 != 0) {
                System.out.print(i + ",  ");
            }
        }
    }
}