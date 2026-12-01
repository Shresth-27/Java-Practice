
public class Strings2{
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Tony");
        System.out.println(sb);

        // //Char at index...
        // System.out.println(sb.charAt(0));

        // //Set char at index...
        // sb.setCharAt(0, 'P');
        // System.out.println(sb);

        // Insert char at index...
        sb.insert(2, 'n'); // Tony -> Tonny...
        System.out.println(sb);

        // Delete the extra 'n'...
        sb.delete(2, 3); // Tonny -> Tony... (3 is exclusive...It means it will delete the char at index 2 but not at index 3).
        System.out.println(sb);
        
    }
}