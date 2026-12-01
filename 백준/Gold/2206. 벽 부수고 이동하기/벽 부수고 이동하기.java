import java.io.*;
import java.util.*;

public class Main {
    public static int N, M;
    public static int[][] board;
    public static int[][][] dist;
    public static int[] dirY = new int[] {1, 0, -1, 0};
    public static int[] dirX = new int[] {0, 1, 0, -1};
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        board = new int[N][M];
        dist = new int[N][M][2];
        dist[0][0][0] = 1;
        dist[0][0][1] = 1;
        
        for (int i = 0; i < N; i++) {
            String line = br.readLine();
            
            for (int j = 0; j < M; j++) {
                board[i][j] = line.charAt(j) - '0';
            }
        }
        
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {0, 0, 0});
        
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int cy = cur[0];
            int cx = cur[1];
            int breakCnt = cur[2];
            
            for (int d = 0; d < 4; d++) {
                int ny = cy + dirY[d];
                int nx = cx + dirX[d];
                
                if (inRange(ny, nx)) {
                    if (board[ny][nx] == 1 && breakCnt == 0 && dist[ny][nx][breakCnt + 1] == 0) {
                        queue.add(new int[] {ny, nx, breakCnt + 1});
                        dist[ny][nx][breakCnt + 1] = dist[cy][cx][breakCnt] + 1;
                    }
                    
                    if (board[ny][nx] == 0 && dist[ny][nx][breakCnt] == 0) {
                        queue.add(new int[] {ny, nx, breakCnt});
                        dist[ny][nx][breakCnt] = dist[cy][cx][breakCnt] + 1;
                    }
                }
            }
        }
        
        int result = 1_000_000_000;
        if (dist[N - 1][M - 1][0] > 0) result = Math.min(result, dist[N - 1][M - 1][0]);
        if (dist[N - 1][M - 1][1] > 0) result = Math.min(result, dist[N - 1][M - 1][1]);
        
        if (result == 1_000_000_000) System.out.println(-1);
        else System.out.println(result);
    }
    
    public static boolean inRange(int y, int x) {
        return y >= 0 && y < N && x >= 0 && x < M;
    }
}