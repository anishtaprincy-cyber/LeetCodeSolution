class Solution {

    private int[][] dp;
    private int rows;
    private int cols;

    private final int[][] directions = {
        {0, 1},
        {0, -1},
        {1, 0},
        {-1, 0}
    };

    public int longestIncreasingPath(int[][] matrix) {
        rows = matrix.length;
        cols = matrix[0].length;

        dp = new int[rows][cols];

        int result = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result = Math.max(result, dfs(matrix, i, j));
            }
        }

        return result;
    }

    private int dfs(int[][] matrix, int r, int c) {

        if (dp[r][c] != 0) {
            return dp[r][c];
        }

        dp[r][c] = 1;

        for (int[] dir : directions) {
            int nr = r + dir[0];
            int nc = c + dir[1];

            if (nr >= 0 && nr < rows &&
                nc >= 0 && nc < cols &&
                matrix[nr][nc] > matrix[r][c]) {

                dp[r][c] = Math.max(
                    dp[r][c],
                    1 + dfs(matrix, nr, nc)
                );
            }
        }

        return dp[r][c];
    }
}