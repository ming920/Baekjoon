import java.io.*;
import java.util.*;

public class Main {
    public static int N, M;
    public static int[][] board;
    public static boolean[][] visited;
    public static int[] dirY = new int[] {1, 0, -1, 0};
    public static int[] dirX = new int[] {0, 1, 0, -1};
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        board = new int[N][M];
        visited = new boolean[N][M];
        
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            
            for (int j = 0; j < M; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        
        int resCnt = 0;
        int maxArea = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (board[i][j] == 1 && !visited[i][j]) {
                    resCnt++;
                    maxArea = Math.max(bfs(i, j), maxArea);
                }
            }
        }
        
        System.out.println(resCnt);
        System.out.print(maxArea);
    }
    
    public static int bfs(int y, int x) {
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{y, x});
        visited[y][x] = true;
        int cnt = 1;
        
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int cy = cur[0];
            int cx = cur[1];
            
            for (int d = 0; d < 4; d++) {
                int ny = cy + dirY[d];
                int nx = cx + dirX[d];
                
                if (inRange(ny, nx) && board[ny][nx] == 1 && !visited[ny][nx]) {
                    queue.add(new int[] {ny, nx});
                    visited[ny][nx] = true;
                    cnt++;
                }
            }
        }
        
        return cnt;
    }
    
    public static boolean inRange(int y, int x) {
        return y < N && y >= 0 && x < M && x >= 0;
    }
}