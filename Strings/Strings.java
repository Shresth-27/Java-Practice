import java.util.*;
public class Strings{
    public static void main(String[] args) {
        //String Declaration
        //String name = "Shresth";
        //String Fullname = "Shresth Chourasiya";
        //String sentence = "My name is shresth chourasiya.";
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine(); //nextLine print spaces and next word(ex.. input - Tony Stark and output - Tony Stark). But next print first word only.. (ex input - Tony Stark and output is - Tony).
        System.out.println("Your name is :" + name);
    }
}