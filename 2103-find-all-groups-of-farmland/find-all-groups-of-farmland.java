
class Solution {

    int[] dr = {-1, 1, 0, 0};
    int[] dc = {0, 0, -1, 1};

    public int[] bfs(int[][] land, boolean[][] vis, int i, int j) {
        int m = land.length;
        int n = land[0].length;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{i, j});
        vis[i][j] = true;
        int minRow = i, minCol = j;
        int maxRow = i, maxCol = j;
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            minRow = Math.min(minRow, r);
            minCol = Math.min(minCol, c);
            maxRow = Math.max(maxRow, r);
            maxCol = Math.max(maxCol, c);
            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];
                if (nr >= 0 && nc >= 0 && nr < m && nc < n &&
                    land[nr][nc] == 1 && !vis[nr][nc]) {
                    vis[nr][nc] = true;
                    q.offer(new int[]{nr, nc});
                }
            }
        }
        return new int[]{minRow, minCol, maxRow, maxCol};
    }
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        boolean[][] vis = new boolean[m][n];
        List<int[]> ans = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1 && !vis[i][j]) {
                    ans.add(bfs(land, vis, i, j));
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}
