// Input an email from the user. You have to create a username from the email by deleting the part that comes after ‘@’. Display that username to the user.
// Example : 
// email = “shresthchourasiya27@gmail.com” ; username = “shresthchourasiya27” 

import java.util.*;

public class HomeWork3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String email = sc.next();
        String Username = "";

        for(int i = 0; i<email.length(); i++){
            if(email.charAt(i) == '@'){
                break;
            }else{
                Username += email.charAt(i);
            }
        }

        System.out.println(Username);

    }
}

