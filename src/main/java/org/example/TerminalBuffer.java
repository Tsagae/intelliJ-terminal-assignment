package org.example;

public class TerminalBuffer {
    private final int width;
    private final int height;
    private final int scrollBackMaxSize;

    public TerminalBuffer(int width, int height, int scrollBackMaxSize) {
        if (width <= 0)
            throw new IllegalArgumentException("Width can't be less than one");
        if (height <= 0)
            throw new IllegalArgumentException("Height can't be less than one");
        if (scrollBackMaxSize <= 0)
            throw new IllegalArgumentException("Scrollback max size can't be less than one");
        this.width = width;
        this.height = height;
        this.scrollBackMaxSize = scrollBackMaxSize;
    }

    public String getLine(int i) {
        return " ".repeat(this.width);
    }

    public void write(String test) {
    }
}
