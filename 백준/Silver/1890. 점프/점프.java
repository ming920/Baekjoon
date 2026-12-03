import java.io.*;
import java.util.*;

public class Main {
    public static int N;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        
        int[][] board = new int[N][N];
        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        
        long[][] cnt = new long[N][N];
        cnt[0][0] = 1;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (inRange(i + board[i][j], j) && board[i][j] != 0) cnt[i + board[i][j]][j] += cnt[i][j];
                if (inRange(i, j + board[i][j]) && board[i][j] != 0) cnt[i][j + board[i][j]] += cnt[i][j];
            }
        }
        
        System.out.println(cnt[N - 1][N - 1]);
    }
    
    public static boolean inRange(int y, int x) {
        return y >= 0 && y < N && x >= 0 && x < N;
    }
}