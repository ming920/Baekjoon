import java.io.*;
import java.util.*;

public class Main {
    public static int R, C;
    public static char[][] board;
    public static int[][] fire;
    public static int[][] jihun;
    public static int[] dirY = new int[] {1, 0, -1, 0};
    public static int[] dirX = new int[] {0, 1, 0, -1};
    
    public static void main(String[] args ) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        board = new char[R][C];
        fire = new int[R][C];
        jihun = new int[R][C];
        
        Queue<int[]> fireQ = new ArrayDeque<>();
        Queue<int[]> jihunQ = new ArrayDeque<>();
        for (int i = 0 ; i < R; i++) {
            String line = br.readLine();
            
            for (int j = 0; j < C; j++) {
                board[i][j] = line.charAt(j);
                fire[i][j] = 1_000_000_000;
                jihun[i][j] = -1;
                
                
                if (board[i][j] == 'J') {
                    jihunQ.add(new int[] {i, j});
                    jihun[i][j] = 0;
                } else if (board[i][j] == 'F') {
                    fireQ.add(new int[] {i, j});
                    fire[i][j] = 0;
                }
            }
        }
        
        while (!jihunQ.isEmpty()) {
            int[] cur = jihunQ.poll();
            int cy = cur[0];
            int cx = cur[1];
            
            for (int d = 0; d < 4; d++) {
                int ny = cy + dirY[d];
                int nx = cx + dirX[d];
                
                if (inRange(ny, nx) && board[ny][nx] != '#' && jihun[ny][nx] == -1) {
                    jihunQ.add(new int[] {ny, nx});
                    jihun[ny][nx] = jihun[cy][cx] + 1;
                }
            }
        }
        
        while (!fireQ.isEmpty()) {
            int[] cur = fireQ.poll();
            int cy = cur[0];
            int cx = cur[1];
            
            for (int d = 0; d < 4; d++) {
                int ny = cy + dirY[d];
                int nx = cx + dirX[d];
                
                if (inRange(ny, nx) && board[ny][nx] != '#' && fire[ny][nx] == 1_000_000_000) {
                    fireQ.add(new int[] {ny, nx});
                    fire[ny][nx] = fire[cy][cx] + 1;
                }
            }
        }
        
        
        int result = 1_000_000_000;
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (i == 0 || j == 0 || i == R - 1 || j == C - 1) {
                    if (jihun[i][j] < fire[i][j] && jihun[i][j] != -1) {
                        result = Math.min(result, jihun[i][j]);
                    }
                }
            }
        }
        if (result == 1_000_000_000) System.out.println("IMPOSSIBLE");
        else System.out.println(result + 1);
    }
    
    public static boolean inRange(int y, int x) {
        return y >= 0 && y < R && x >= 0 && x < C;
    }
}