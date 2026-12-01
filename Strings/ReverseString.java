public class ReverseString {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("hello");

        for(int i=0; i<sb.length()/2; i++){ // 5/2=2...It means we will run the loop for 2 times only...
            int front = i;
            int back = sb.length() - 1 - i; // 5-1-0=4, 5-1-1=3, 5-1-2=2, 5-1-3=1, 5-1-4=0...

            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);

            sb.setCharAt(front, backChar);
            sb.setCharAt(back, frontChar);
        }
        System.out.println(sb); // olleh...
    }
}
