package stringprintproblems;

public class PrintASCII_Value {


    public static void main(String[] args) {

        String s = "ATOMATION";

        for (int i = 0; i<s.length(); i++){
            char c = s.charAt(i);

            System.out.println("ASCII value for " + c + " "+ "is : " + (int) c );
        }
    }
}
