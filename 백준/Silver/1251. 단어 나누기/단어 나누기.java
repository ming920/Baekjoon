import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String word = br.readLine();
        int N = word.length();
        
        String result = "zzz";
        for (int i = 0; i < N - 2; i++) {
            for (int j = i + 1; j < N - 1; j++) {
                String first = word.substring(0, i + 1);
                String reverseFirst = new StringBuilder(first).reverse().toString();
                String second = word.substring(i + 1, j + 1);
                String reverseSecond = new StringBuilder(second).reverse().toString();
                String third = word.substring(j + 1);
                String reverseThird = new StringBuilder(third).reverse().toString();
                
                String reverseWord = reverseFirst + reverseSecond + reverseThird;
                if (result.compareTo(reverseWord) > 0) result = reverseWord;
            }
        }
        
        System.out.println(result);
    }
}