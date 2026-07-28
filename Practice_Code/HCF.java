public class HCF {
    
    public static void main(String[] args) {
        int num1 = 5;
        int num2= 10;

        int n=  Math.factors(num1);
        int m =  factors(num2);

        int a= max(n,m);

        System.out.println("hcf is "+a);
    }
}
