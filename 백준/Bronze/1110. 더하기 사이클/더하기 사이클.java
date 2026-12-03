import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(br.readLine());
        int next = num, cnt = 0;
        
        do {
            int first = next / 10;
            int second = next % 10;
            next = (second * 10) + (first + second) % 10;
            cnt++;
        } while (num != next);
        
        System.out.println(cnt);
    }
}