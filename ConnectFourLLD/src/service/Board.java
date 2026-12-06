package service;

import enums.DiscColor;

public class Board {

    private final int ROW = 6;
    private final int COLS = 7;
    final DiscColor[][] grid = new DiscColor[ROW][COLS];

    public Board() {
    }

    public int getRows() {
        return this.ROW;
    }

    public int getCols() {
        return this.COLS;
    }

    public int placeDisc(int col, DiscColor color) {
        if (canPlace(col)) {
            for (int i = ROW - 1; i >= 0; --i) {
                if (grid[i][col] == null) {
                    grid[i][col] = color;
                    return i;
                }
            }
        }
        return -1;
    }

    public boolean isFull() {
        for (int i = 0; i < COLS; i++) {
            if (grid[0][i] == null) {
                return false; // needed correction here earlier we were returning true here
            }
        }
        return true; // same here we were returning false earlier
    }

    public boolean checkWin(int row, int col, DiscColor color) {
        if (!inBounds(row, col) || grid[row][col] != color) {
            return false;
        }
        int[][] dir = {{1, 0}, {0, 1}, {1, 1}, {-1, 1}};

        for (int[] d : dir) {
            int count = 1;
            count += countColor(row, col, d[0], d[1], color);
            count += countColor(row, col, -d[0], -d[1], color);
            if (count >= 4) {
                return true;
            }
        }
        return false;
    }

    public boolean canPlace(int col) {
        return !(col < 0 || col >= this.COLS || grid[0][col] != null);
    }

    public DiscColor getCell(int row, int col) {
        if (!inBounds(row, col)) {
            return null;
        }
        return grid[row][col];
    }

    private int countColor(int row, int col, int dr, int dc, DiscColor color) {
        int count = 0;
        int r = dr + row;
        int c = dc + col;
        while (inBounds(r, c) && grid[r][c] == color) {
            count++;
            r += dr;
            c += dc;
        }
        return count;
    }

    private boolean inBounds(int row, int cols) {
        return row >= 0 && row < ROW && cols >= 0 && cols < COLS;
    }

}
