// Input a string from the user. Create a new string called ‘result’ in which you will replace the letter ‘a’ in the original string with letter ‘i’. 
// Example : 
// original = “Hallo’ ; result = “Hello”
// Original = “xyz” ; result = “xyz”

import java.util.*;

public class HomeWork2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        String result = "";

         for(int i=0; i<str.length(); i++) {
       if(str.charAt(i) == 'a') {
         result += 'e';
       } else {
         result += str.charAt(i);
       }
     }
      
     System.out.println(result);

    }    
}
