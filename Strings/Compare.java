public class Compare{
    public static void main(String[] args) {
        // String str1 = "Tony";
        // String str2 = "Tony";
        
        // //1 s1 > s2 : +ve value
        // //2 s1 == s2 : 0
        // //3 s1 < s2 : -ve value
        
        // if(str1.compareTo(str2) == 0) {
        //     System.out.println("Strings are equal");
        // }else {
        //     System.out.println("Strings are not equal");
        // }
        //Compare....
        String sentence = "Shresth Chourasiya"; //Index start with 0. And end with length(-1)//(It means Shresth = 7 characters and index start with 0 so end 7 so print Shresth)(7-1=6);
        String name = sentence.substring(0 , 7);
        System.out.println(name);
        //Strings Are Immutable...
    }
}