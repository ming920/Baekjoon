import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        
        char[][] board = new char[N][N];
        for (int i = 0; i < N; i++) {
            String line = br.readLine();
            for (int j = 0; j < N; j++) {
                board[i][j] = line.charAt(j);
            }
        }
        
        int rowCnt = 0;
        for (int i = 0; i < N; i++) {
            int cnt = 0;
            
            for (int j = 1; j < N; j++) {
                if (board[i][j] == board[i][j - 1] && board[i][j] == '.') {
                    cnt++;
                    continue;
                }
                
                if (board[i][j] == 'X') {
                    if (cnt >= 1) rowCnt++;
                    cnt = 0;
                }
            }
            
            if (cnt >= 1) rowCnt++;
        }
        
        int colCnt = 0;
        for (int i = 0; i < N; i++) {
            int cnt = 0;
            
            for (int j = 1; j < N; j++) {
                if (board[j][i] == board[j - 1][i] && board[j][i] == '.')  {
                    cnt++;
                    continue;
                }
                
                if (board[j][i] == 'X') {
                    if (cnt >= 1) colCnt++;
                    cnt = 0;
                }
            }
            
            if (cnt >= 1) colCnt++;
        }
        
        System.out.println(rowCnt + " " + colCnt);
    }
}