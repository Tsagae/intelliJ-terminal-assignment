package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class TerminalBufferTest {

    @Test
    void initBufferOK() {
        var width = 10;
        var height = 10;
        var scrollbackMaxSize = 10;
        var tb = new TerminalBuffer(width, height, scrollbackMaxSize);
        assertEquals(" ".repeat(width), tb.getLine(0));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0})
    void initBufferError(int size) {
        assertThrows(IllegalArgumentException.class, () -> new TerminalBuffer(size, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> new TerminalBuffer(1, size, 1));
        assertThrows(IllegalArgumentException.class, () -> new TerminalBuffer(1, 1, size));
    }

    @Test
    void writeEmptyBufferReadTest() {
        var width = 10;
        var tb = new TerminalBuffer(width, 10, 10);
        tb.write("test");
        assertEquals("test      ", tb.getLine(0));
    }

    @Test
    void overwriteTest() {
        var width = 10;
        var tb = new TerminalBuffer(width, 10, 10);
        tb.write("test");
        assertEquals("test      ", tb.getLine(0));
    }
}