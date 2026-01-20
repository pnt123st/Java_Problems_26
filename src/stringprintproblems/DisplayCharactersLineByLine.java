package stringprintproblems;

public class DisplayCharactersLineByLine {


    public static void main(String[] args) {


        String s = "AUTOMATION";

        for (int i = 0; i<s.length(); i++){
            char c = s.charAt(i);

            System.out.println(c);
        }
    }
}
