package com.example.tictactoe;

import java.util.Scanner;

public final class TicTacToeApplication {
    private TicTacToeApplication() { }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            GameConfig config = chooseConfig(scanner);
            Game game = new Game(config);

            System.out.println("\\nEnter row and column (0-" + (config.boardSize() - 1)
                    + "), separated by a space. Example: 1 2");
            while (!game.status().isFinished()) {
                printBoard(game.boardSnapshot());
                System.out.print("Player " + game.currentPlayer()
                        + ", enter your move: ");

                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a numeric row.");
                    scanner.nextLine();
                    continue;
                }
                int row = scanner.nextInt();
                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a numeric column.");
                    scanner.nextLine();
                    continue;
                }
                int column = scanner.nextInt();

                try {
                    game.play(row, column);
                } catch (InvalidMoveException ex) {
                    System.out.println("Invalid move: " + ex.getMessage());
                }
            }

            printBoard(game.boardSnapshot());
            if (game.status() == GameStatus.DRAW) {
                System.out.println("The game is a draw!");
            } else {
                System.out.println("Player " + (game.status() == GameStatus.X_WON ? "X" : "O")
                        + " wins!");
            }
        }
    }

    private static GameConfig chooseConfig(Scanner scanner) {
        System.out.println("Choose board: 1) 3x3");
        while (true) {
            System.out.print("Your choice: ");
            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                if (choice == 1) return GameConfig.classic();
//                if (choice == 2) return GameConfig.fourByFour();
//                if (choice == 3) return GameConfig.fiveByFive();
                System.out.println("Choose 1");
            }
            System.out.println("Please enter 1");
            scanner.nextLine();
        }
    }

    private static void printBoard(Player[][] cells) {
        System.out.println();
        for (int row = 0; row < cells.length; row++) {
            for (int column = 0; column < cells.length; column++) {
                String value = cells[row][column] == null
                        ? " " : String.valueOf(cells[row][column].symbol());
                System.out.print(" " + value + " ");
                if (column < cells.length - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (row < cells.length - 1) {
                System.out.println("----".repeat(cells.length - 1) + "---");
            }
        }
        System.out.println();
    }
}
