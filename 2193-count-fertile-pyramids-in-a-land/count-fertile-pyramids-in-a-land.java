
class Solution {
    public int countInvertedPyramids(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] dp = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            dp[i] = grid[i].clone();
        }
        int result = 0;
        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols - 1; j++) {
                if (dp[i][j] == 1 && dp[i - 1][j] > 0) {
                    dp[i][j] = Math.min(
                        dp[i - 1][j - 1],
                        Math.min(dp[i - 1][j], dp[i - 1][j + 1])
                    ) + 1;
                    result += dp[i][j] - 1;
                }
            }
        }
        return result;
    }
    public int countPyramids(int[][] grid) {
        int rows = grid.length;
        int result = countInvertedPyramids(grid);
        for (int i = 0; i < rows / 2; i++) {
            int[] temp = grid[i];
            grid[i] = grid[rows - 1 - i];
            grid[rows - 1 - i] = temp;
        }
        result += countInvertedPyramids(grid);
        return result;
    }
}
