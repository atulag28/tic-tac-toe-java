# Tic-Tac-Toe (Java 17 + Maven)

## Overview

A two-player, console-based Tic-Tac-Toe application implemented in Java. The game logic is separated from the console interface so that the same domain classes can be reused by another interface, such as a REST API or web application.

## Rules implemented

- Two human players: X and O; X starts.
- Classic 3x3 board: 3 consecutive marks win.
- Optional 4x4 and 5x5 variations: 4 consecutive marks win, as described in the exercise.
- Winning lines can be horizontal, vertical, main diagonal or anti-diagonal.
- A draw occurs when the board is full and neither player has won.
- Invalid moves do not change the board or the current player.
- A finished game cannot accept further moves. `reset()` starts a new game.

## Coordinate system

The console application uses **zero-based row and column coordinates**, consistent with the `Game`, `Board` and `WinDetector` classes.

- The top-left cell is `(0, 0)`.
- The centre cell on a 3x3 board is `(1, 1)`.
- The bottom-right cell on a 3x3 board is `(2, 2)`.
- For an N x N board, valid row and column values are from `0` to `N - 1`.

Enter the row and column separated by a space.

Example for a 3x3 board:

```text
Choose board: 1) 3x3
Your choice: 1

Player X, enter your move: 1 1
Player O, enter your move: 0 0
Player X, enter your move: 2 2
```

In this example, X is placed in the centre, O in the top-left cell, and X in the bottom-right cell.

## Design

- `GameConfig`: holds the board size and winning length.
- `Board`: owns the cells and validates cell placement.
- `Game`: manages player turns, moves and the game lifecycle.
- `WinDetector`: checks the four winning axes through the latest move.
- `TicTacToeApplication`: provides the console interface. The domain logic does not depend on console input or output.

The separation between the game rules and the user interface means another interface (for example, REST, web or mobile) could call `Game.play(row, column)` without changing the core game logic.

## Run

Requirements:

- JDK 17 or later
- Apache Maven

Run the tests:

```bash
mvn clean test
```

Start the console application:

```bash
mvn exec:java
```

You can also run `TicTacToeApplication.main()` directly from your IDE.

## Tests

Run all tests with:

```bash
mvn test
```

Run the game tests only:

```bash
mvn -Dtest=GameTest test
```

## Complexity

For each move, win detection scans at most four axes in both directions. Its worst-case time complexity is O(N) for an N x N board. A move and board update otherwise take O(1) time. Board storage is O(N²).

## Important design decision
The exercise specifies that the 4x4 and 5x5 variations require four consecutive marks. The corresponding configurations are `GameConfig(4, 4)` and `GameConfig(5, 4)`. If the winning-length requirement changes, it can be adjusted through configuration without changing the win-detection algorithm.
