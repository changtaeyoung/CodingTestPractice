import java.util.*;
import java.io.*;

public class Main {
    static Queue<int[]> q;
    static int freshT, days;
    static int[] dx = {0, 0, 0, 0, 1, -1};
    static int[] dy = {0, 0, 1, -1, 0, 0};
    static int[] dz = {1, -1, 0, 0, 0, 0};
    static int[][][] boxes;

    public static void bfs() {
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            if (days < cur[3]) days = cur[3]; // 일수 갱신

            for (int i = 0; i < 6; i++) {
                int nx = cur[0] + dx[i];
                int ny = cur[1] + dy[i];
                int nz = cur[2] + dz[i];

                if (nx >= 0 && nx < boxes.length && ny >= 0 && ny < boxes[0].length
                    && nz >= 0 && nz < boxes[0][0].length) {
                    if (boxes[nx][ny][nz] == 0) {
                        boxes[nx][ny][nz] = 1;
                        freshT--;
                        q.offer(new int[]{nx, ny, nz, cur[3] + 1});
                    }
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        q = new ArrayDeque<>();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int m = Integer.parseInt(st.nextToken()); // 가로 (한 줄에 들어오는 개수)
        int n = Integer.parseInt(st.nextToken()); // 세로 (줄 수)
        int h = Integer.parseInt(st.nextToken());

        boxes = new int[n][m][h]; // [세로][가로][높이]
        freshT = 0;
        days = 0;

        for (int i = 0; i < h; i++) {
            for (int j = 0; j < n; j++) {         // 세로
                st = new StringTokenizer(br.readLine());

                for (int k = 0; k < m; k++) {     // 가로
                    int num = Integer.parseInt(st.nextToken());

                    boxes[j][k][i] = num;

                    if (num == 1) {
                        q.offer(new int[]{j, k, i, 0});
                    }
                    else if (num == 0) {
                        freshT++;
                    }
                }
            }
        }

        if (freshT == 0) {
            System.out.print(0);
            return;
        }

        bfs();

        if (freshT > 0) {
            System.out.print(-1);
        }
        else {
            System.out.print(days);
        }
    }
}