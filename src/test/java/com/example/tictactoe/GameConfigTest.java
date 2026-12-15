package com.example.tictactoe;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameConfigTest {
    @Test
    void providesRequestedBoardConfigurations() {
        assertEquals(new GameConfig(3, 3), GameConfig.classic());
    }

    @Test
    void rejectsInvalidConfigurations() {
        assertThrows(IllegalArgumentException.class, () -> new GameConfig(2, 3));
    }
}
