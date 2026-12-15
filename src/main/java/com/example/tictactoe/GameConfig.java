package com.example.tictactoe;

/**
 * Immutable rules/configuration for a game.
 * For the exercise: 3x3 requires 3 in a row; 4x4 and 5x5 require 4.
 */
public record GameConfig(int boardSize, int winningLength) {
    public GameConfig {
        if (boardSize < 3) {
            throw new IllegalArgumentException("Board size must be at least 3.");
        }
        if (winningLength < 3 || winningLength > boardSize) {
            throw new IllegalArgumentException(
                    "Winning length must be between 3 and board size.");
        }
    }

    public static GameConfig classic() {
        return new GameConfig(3, 3);
    }

//    public static GameConfig fourByFour() {
//        return new GameConfig(4, 4);
//    }
//
//    public static GameConfig fiveByFive() {
//        return new GameConfig(5, 4);
//    }
}
