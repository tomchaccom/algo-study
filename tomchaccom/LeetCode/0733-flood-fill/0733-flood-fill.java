class Solution {
    int[] dx = {0, 0, -1, 1};
    int[] dy = {-1, 1, 0, 0};

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int startColor = image[sr][sc];      // 칠하기 전에 한 번만 읽기
        if (startColor == color) return image;

        image[sr][sc] = color;               // 시작 칸도 칠하기
        fill(image, sr, sc, startColor, color);
        return image;
    }

    public void fill(int[][] image, int sr, int sc, int startColor, int color) {
        int r = image.length;
        int c = image[0].length;

        for (int i = 0; i < 4; i++) {
            int nx = sr + dx[i];
            int ny = sc + dy[i];

            if (nx < 0 || ny < 0 || nx >= r || ny >= c) continue;
            if (image[nx][ny] != startColor) continue;

            image[nx][ny] = color;
            fill(image, nx, ny, startColor, color);
        }
    }
}