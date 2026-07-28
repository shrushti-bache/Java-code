import javax.crypto.spec.PBEKeySpec;

public class Palidrome {
      public static boolean ispalindrome(String s){
        
        String clean = s.toLowerCase().trim();
        String reverse= "";
        int sizeOfString = clean.length();

        for(int i = sizeOfString-1;i>=0;i--){
            reverse+= clean.charAt(i);

        }
         return clean.equals(reverse);
      }

    public static void main(String[] args) {
        System.out.println(ispalidrome("nayan"));
        System.out.println(ispalidrome("racer"));
    }
    
}
