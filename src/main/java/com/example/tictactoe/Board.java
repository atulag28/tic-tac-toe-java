package com.example.tictactoe;

import java.util.Arrays;

/** Owns the grid and enforces board-level constraints. Coordinates are zero-based. */
public final class Board {
    private final int size;
    private final Player[][] cells;
    private int occupiedCells;

    public Board(int size) {
        if (size < 3) {
            throw new IllegalArgumentException("Board size must be at least 3.");
        }
        this.size = size;
        this.cells = new Player[size][size];
    }

    public int size() {
        return size;
    }

    public boolean isInside(int row, int column) {
        return row >= 0 && row < size && column >= 0 && column < size;
    }

    public boolean isEmpty(int row, int column) {
        return cells[row][column] == null;
    }

    public Player getCell(int row, int column) {
        if (!isInside(row, column)) {
            throw new IndexOutOfBoundsException("Cell is outside the board.");
        }
        return cells[row][column];
    }

    public void place(int row, int column, Player player) {
        if (!isInside(row, column)) {
            throw new InvalidMoveException("Coordinates are outside the board.");
        }
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }
        if (!isEmpty(row, column)) {
            throw new InvalidMoveException("That cell is already occupied.");
        }
        cells[row][column] = player;
        occupiedCells++;
    }

    public boolean isFull() {
        return occupiedCells == size * size;
    }

    public void clear() {
        for (int row = 0; row < size; row++) {
            Arrays.fill(cells[row], null);
        }
        occupiedCells = 0;
    }

    /** Returns a defensive copy so callers cannot mutate the game board. */
    public Player[][] snapshot() {
        Player[][] copy = new Player[size][];
        for (int row = 0; row < size; row++) {
            copy[row] = Arrays.copyOf(cells[row], size);
        }
        return copy;
    }
}
