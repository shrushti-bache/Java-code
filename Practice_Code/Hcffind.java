
public class Hcffind {
    public static void main(String[] args) {
        int num1 = 5;
        int num2 = 10;
        int hcf = 1;
        for (int i = 0;i<= Math.min(num1,num2); i++) {
            if (i % num1 == 0 && i % num2 == 0) {
                hcf = i;
            }
        }
        System.out.println("HCF is:" + hcf);
    }
}
