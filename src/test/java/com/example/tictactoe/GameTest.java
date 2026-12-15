package com.example.tictactoe;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    @Test
    void xStartsAndPlayersAlternate() {
        Game game = new Game(GameConfig.classic());
        assertEquals(Player.X, game.currentPlayer());
        game.play(0, 0);
        assertEquals(Player.O, game.currentPlayer());
        game.play(1, 0);
        assertEquals(Player.X, game.currentPlayer());
    }

    @Test
    void detectsHorizontalWin() {
        Game game = new Game(GameConfig.classic());
        game.play(0, 0); game.play(1, 0);
        game.play(0, 1); game.play(1, 1);
        assertEquals(GameStatus.IN_PROGRESS, game.status());
        assertEquals(GameStatus.X_WON, game.play(0, 2));
        assertEquals(GameStatus.X_WON, game.status());
    }

    @Test
    void detectsVerticalWin() {
        Game game = new Game(GameConfig.classic());
        game.play(0, 0); game.play(0, 1);
        game.play(1, 0); game.play(1, 1);
        assertEquals(GameStatus.X_WON, game.play(2, 0));
    }

    @Test
    void detectsMainDiagonalWin() {
        Game game = new Game(GameConfig.classic());
        game.play(0, 0); game.play(0, 1);
        game.play(1, 1); game.play(0, 2);
        assertEquals(GameStatus.X_WON, game.play(2, 2));
    }

    @Test
    void detectsAntiDiagonalWin() {
        Game game = new Game(GameConfig.classic());
        game.play(0, 2); game.play(0, 0);
        game.play(1, 1); game.play(1, 0);
        assertEquals(GameStatus.X_WON, game.play(2, 0));
    }

    @Test
    void rejectsOutOfRangeMoveWithoutChangingTurnOrBoard() {
        Game game = new Game(GameConfig.classic());
        assertThrows(InvalidMoveException.class, () -> game.play(-1, 0));
        assertEquals(Player.X, game.currentPlayer());
        assertNull(game.boardSnapshot()[0][0]);
    }

    @Test
    void rejectsOccupiedCellWithoutChangingTurn() {
        Game game = new Game(GameConfig.classic());
        game.play(0, 0);
        assertThrows(InvalidMoveException.class, () -> game.play(0, 0));
        assertEquals(Player.O, game.currentPlayer());
    }

    @Test
    void rejectsMovesAfterWin() {
        Game game = new Game(GameConfig.classic());
        game.play(0, 0); game.play(1, 0);
        game.play(0, 1); game.play(1, 1);
        game.play(0, 2);
        assertThrows(InvalidMoveException.class, () -> game.play(2, 2));
    }

    @Test
    void detectsDrawWhenBoardIsFull() {
        Game game = new Game(GameConfig.classic());
        int[][] moves = {
                {0,0}, {0,1}, {0,2},
                {1,1}, {1,0}, {1,2},
                {2,1}, {2,0}, {2,2}
        };
        for (int[] move : moves) {
            game.play(move[0], move[1]);
        }
        assertEquals(GameStatus.DRAW, game.status());
    }

//    @Test
//    void detectsFourConsecutiveOnFourByFour() {
//        Game game = new Game(GameConfig.fourByFour());
//        game.play(0,0); game.play(1,0);
//        game.play(0,1); game.play(1,1);
//        game.play(0,2); game.play(1,2);
//        assertEquals(GameStatus.X_WON, game.play(0,3));
//    }
//
//    @Test
//    void detectsFourConsecutiveOnFiveByFive() {
//        Game game = new Game(GameConfig.fiveByFive());
//        game.play(2,0); game.play(0,0);
//        game.play(2,1); game.play(0,1);
//        game.play(2,2); game.play(0,2);
//        assertEquals(GameStatus.X_WON, game.play(2,3));
//    }
//
//    @Test
//    void doesNotDeclareWinForOnlyThreeOnFourByFour() {
//        Game game = new Game(GameConfig.fourByFour());
//        game.play(0,0); game.play(1,0);
//        game.play(0,1); game.play(1,1);
//        assertEquals(GameStatus.IN_PROGRESS, game.play(0,2));
//    }

    @Test
    void boardSnapshotCannotMutateInternalBoard() {
        Game game = new Game(GameConfig.classic());
        Player[][] snapshot = game.boardSnapshot();
        snapshot[0][0] = Player.O;
        assertNull(game.boardSnapshot()[0][0]);
    }

//    @Test
//    void detectsFiveByFiveDiagonalWin() {
//        Game game = new Game(GameConfig.fiveByFive());
//        game.play(0,0); game.play(0,1);
//        game.play(1,1); game.play(0,2);
//        game.play(2,2); game.play(1,0);
//        assertEquals(GameStatus.X_WON, game.play(3,3));
//    }

    @Test
    void resetStartsFreshGameWithX() {
        Game game = new Game(GameConfig.classic());
        game.play(0,0);
        game.reset();
        assertEquals(GameStatus.IN_PROGRESS, game.status());
        assertEquals(Player.X, game.currentPlayer());
        assertNull(game.boardSnapshot()[0][0]);
    }

    @Test
    void rejectsMoveAfterDraw() {
        Game game = new Game(GameConfig.classic());
        int[][] moves = {
                {0,0}, {0,1}, {0,2},
                {1,1}, {1,0}, {1,2},
                {2,1}, {2,0}, {2,2}
        };
        for (int[] move : moves) game.play(move[0], move[1]);
        assertThrows(InvalidMoveException.class, () -> game.play(0,0));
    }
}
