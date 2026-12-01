public class CharAt{
    public static void main(String[] args) {
        String firstname ="Shresth";
        String lastname ="Chourasiya";
        String FullName = firstname + " " + lastname;
        //*Shresth Chourasiya*
        System.out.println(FullName.length());

            //CharAT Function...
        for(int i=0; i<FullName.length(); i++){
            System.out.println(FullName.charAt(i));
        }
    }
}