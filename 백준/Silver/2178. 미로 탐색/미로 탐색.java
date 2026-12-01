import java.io.*;
import java.util.*;

public class Main {
    public static int N, M;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        int[][] board = new int[N][M];
        
        for (int i = 0; i < N; i++) {
            String line = br.readLine();
            
            for (int j = 0; j < M; j++) {
                board[i][j] = line.charAt(j) - '0';
            }
        }
        
        int[][] dist = new int[N][M];
        int[] dirY = new int[] {0, 1, 0, -1};
        int[] dirX = new int[] {1, 0, -1, 0};
        Queue<int[]> queue = new ArrayDeque<>();
        
        queue.add(new int[] {0, 0});
        dist[0][0] = 1;
        
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int cy = cur[0];
            int cx = cur[1];
             
            for (int d = 0; d < 4; d++) {
                int ny = cy + dirY[d];
                int nx = cx + dirX[d];
                
                if (inRange(ny, nx) && board[ny][nx] == 1 && dist[ny][nx] == 0) {
                    queue.add(new int[] {ny, nx});
                    dist[ny][nx] = dist[cy][cx] + 1;  
                }
            }
        }
        
        System.out.println(dist[N - 1][M - 1]);
    }
    
    public static boolean inRange(int y, int x) {
        return y >= 0 && y < N && x >= 0 && x < M;
    }
}