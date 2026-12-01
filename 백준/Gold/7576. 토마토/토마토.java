import java.io.*;
import java.util.*;

public class Main {
    public static int N, M;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        int[][] board = new int[N][M];
        int[][] days = new int[N][M];
        boolean[][] visited = new boolean[N][M];
        Queue<int[]> queue = new ArrayDeque<>();
        
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            
            for (int j = 0; j < M; j++) {
                days[i][j] = -1;
                board[i][j] = Integer.parseInt(st.nextToken());
                
                if (board[i][j] == 1) {
                    queue.add(new int[] {i, j});
                    visited[i][j] = true;
                    days[i][j] = 0;
                }
            }
        }
        
        int[] dirY = new int[] {1, 0, -1, 0};
        int[] dirX = new int[] {0, 1, 0, -1};
        
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int cy = cur[0];
            int cx = cur[1];
            
            for (int d = 0; d < 4; d++) {
                int ny = cy + dirY[d];
                int nx = cx + dirX[d];
                
                if (inRange(ny, nx) && board[ny][nx] == 0 && !visited[ny][nx]) {
                    queue.add(new int[] {ny, nx});
                    visited[ny][nx] = true;
                    days[ny][nx] = days[cy][cx] + 1;
                }
            }
        }
        
        int result = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (days[i][j] == -1 && board[i][j] != -1) {
                    System.out.println(-1);
                    return;
                }
                
                result = Math.max(result, days[i][j]);
            }
        }
        
        System.out.println(result);
    }
    
    public static boolean inRange(int y, int x) {
        return y >= 0 && y < N && x >= 0 && x < M;
    }
}