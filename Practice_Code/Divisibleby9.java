import java.util.ArrayList;

public class Divisibleby9 {
    public static void main(String[] args) {
        ArrayList<Integer> numbersdivi = new ArrayList<>();
        int sum=0;


        for(int i=100; i<=200; i++){
            if(i%9==0){
                numbersdivi.add(i);
                sum+=i;
            }
        }
        System.out.println("numbers between 100 to 200 divisible by 9");
        System.out.println(numbersdivi);
        System.out.println(sum);
    }
    
}
