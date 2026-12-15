package com.example.tictactoe;

/**
 * Checks only lines passing through the most recent move.
 * This avoids rescanning every possible line after every turn.
 */
public final class WinDetector {
    private static final int[][] DIRECTIONS = {
            {0, 1},   // horizontal
            {1, 0},   // vertical
            {1, 1},   // main diagonal
            {1, -1}   // anti-diagonal
    };

    public boolean hasWon(Board board, int row, int column,
                          Player player, int winningLength) {
        for (int[] direction : DIRECTIONS) {
            int count = 1;
            count += countInDirection(board, row, column,
                    direction[0], direction[1], player);
            count += countInDirection(board, row, column,
                    -direction[0], -direction[1], player);

            if (count >= winningLength) {
                return true;
            }
        }
        return false;
    }

    private int countInDirection(Board board, int row, int column,
                                 int rowStep, int columnStep, Player player) {
        int count = 0;
        int nextRow = row + rowStep;
        int nextColumn = column + columnStep;

        while (board.isInside(nextRow, nextColumn)
                && board.getCell(nextRow, nextColumn) == player) {
            count++;
            nextRow += rowStep;
            nextColumn += columnStep;
        }
        return count;
    }
}
