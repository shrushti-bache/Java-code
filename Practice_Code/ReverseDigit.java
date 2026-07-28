public class ReverseDigit {
    public static void main(String[] args) {

        int num = 1234;  // declare number
        int reverse = 0;
        int temp = num;

        while(temp != 0){
            int digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp = temp / 10;
        }

        System.out.println("Reversed number of " + num + " = " + reverse);
    }
}

