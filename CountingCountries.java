import java.util.ArrayDeque;
import java.util.Deque;

public class CountingCountries {

    /**
     * Counts the number of distinct connected regions ("countries") in the grid.
     * Two cells belong to the same country if they share the same color and are
     * reachable via up/down/left/right moves through cells of that color.
     *
     * Uses iterative BFS to avoid stack overflow on large inputs.
     *
     * Time: O(N*M)   Space: O(N*M)
     */
    public static int solution(int[][] A) {
        if (A == null || A.length == 0 || A[0].length == 0) return 0;

        int rows = A.length;
        int cols = A[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int countries = 0;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        Deque<int[]> queue = new ArrayDeque<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (!visited[r][c]) {
                    countries++;
                    visited[r][c] = true;
                    queue.addLast(new int[]{r, c});
                    int color = A[r][c];

                    while (!queue.isEmpty()) {
                        int[] cell = queue.pollFirst();
                        for (int d = 0; d < 4; d++) {
                            int nr = cell[0] + dr[d];
                            int nc = cell[1] + dc[d];
                            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                                    && !visited[nr][nc] && A[nr][nc] == color) {
                                visited[nr][nc] = true;
                                queue.addLast(new int[]{nr, nc});
                            }
                        }
                    }
                }
            }
        }
        return countries;
    }

    public static void main(String[] args) {
        // Example: 7×3 grid → 11 countries
        int[][] grid = {
            {5, 4, 4},
            {4, 3, 4},
            {3, 2, 4},
            {2, 2, 2},
            {3, 3, 4},
            {1, 4, 4},
            {4, 1, 1}
        };
        System.out.println(solution(grid)); // 11
    }
}
