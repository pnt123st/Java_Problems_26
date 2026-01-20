package stringprintproblems;

public class Print_LowercaseCharacters {

    public static void main(String[] args) {

        String s = "Selenium Automation Testing";

        for (int i = 0; i<s.length(); i++){
            char c = s.charAt(i);

            if (Character.isLowerCase(c))
                System.out.println(c);
        }
    }
}
