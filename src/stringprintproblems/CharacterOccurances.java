package stringprintproblems;

import java.util.HashMap;
import java.util.Map;

public class CharacterOccurances {


    public static void main(String[] args) {


        String s = "aaasssssdddddddddfff";

        Map<Character,Integer> charCounts = new HashMap<>();

        for (char c : s.toCharArray()) {
            charCounts.put(c,charCounts.getOrDefault(c,0)+1);
        }

        for (Map.Entry<Character,Integer> charCount : charCounts.entrySet()) {
            System.out.println("Characters " +charCount.getKey()+" "+ "appeared : " +charCount.getValue()+" "+"times."   );
        }
    }
}
