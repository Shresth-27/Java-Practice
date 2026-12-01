//Append char to the end of the string...
public class Strings3 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("h");
        sb.append("e");
        sb.append("l");
        sb.append("l");
        sb.append("o"); 
        System.out.println(sb); // hello
        System.out.println(sb.length()); // 5
    }
}
