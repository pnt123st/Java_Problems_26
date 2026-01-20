package stringprintproblems;

public class PrintOnly_Digits {


    public static void main(String[] args) {


        String s = "Selenium 4.12";

        for (int i = 0; i<s.length(); i++){
            char c = s.charAt(i);

            if (Character.isDigit(c))
                System.out.println(c);
        }
    }
}
