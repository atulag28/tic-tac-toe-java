package com.example.tictactoe;

/** Application/domain aggregate: controls turns, moves and terminal game state. */
public final class Game {
    private final GameConfig config;
    private final Board board;
    private final WinDetector winDetector;
    private Player currentPlayer;
    private GameStatus status;

    public Game(GameConfig config) {
        if (config == null) {
            throw new IllegalArgumentException("Game configuration cannot be null.");
        }
        this.config = config;
        this.board = new Board(config.boardSize());
        this.winDetector = new WinDetector();
        this.currentPlayer = Player.X;
        this.status = GameStatus.IN_PROGRESS;
    }

    /**
     * Plays at a zero-based row/column. Invalid moves throw InvalidMoveException
     * and leave the game state unchanged.
     */
    public GameStatus play(int row, int column) {
        ensureGameIsInProgress();

        // Validate before changing state. Board.place also validates defensively.
        if (!board.isInside(row, column)) {
            throw new InvalidMoveException("Coordinates are outside the board.");
        }
        if (!board.isEmpty(row, column)) {
            throw new InvalidMoveException("That cell is already occupied.");
        }

        Player movingPlayer = currentPlayer;
        board.place(row, column, movingPlayer);

        if (winDetector.hasWon(board, row, column, movingPlayer,
                config.winningLength())) {
            status = movingPlayer == Player.X ? GameStatus.X_WON : GameStatus.O_WON;
        } else if (board.isFull()) {
            status = GameStatus.DRAW;
        } else {
            currentPlayer = currentPlayer.opponent();
        }
        return status;
    }

    private void ensureGameIsInProgress() {
        if (status.isFinished()) {
            throw new InvalidMoveException("The game has already finished: " + status);
        }
    }

    /** Starts a fresh game with the same rules; X takes the first turn again. */
    public void reset() {
        board.clear();
        currentPlayer = Player.X;
        status = GameStatus.IN_PROGRESS;
    }

    public GameConfig config() {
        return config;
    }

    public Player currentPlayer() {
        return currentPlayer;
    }

    public GameStatus status() {
        return status;
    }

    public Player[][] boardSnapshot() {
        return board.snapshot();
    }
}
