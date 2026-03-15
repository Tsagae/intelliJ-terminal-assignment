package org.example;

/**
 * Defines all the attributes of a Cell
 * @param ForegroundColor
 * @param BackGroundColor
 * @param style
 */
public record Attributes(Color ForegroundColor, Color BackGroundColor, Style style) {
    public static Attributes defaultAttributes() {
        return new Attributes(Color.WHITE, Color.BLACK, Style.NONE);
    }

    public enum Style {
        NONE,
        BOLD,
        ITALIC,
        UNDERLINE
    }

    public enum Color {
        BLACK,
        RED,
        GREEN,
        YELLOW,
        BLUE,
        PURPLE,
        CYAN,
        WHITE,
        HI_BLACK,
        HI_RED,
        HI_GREEN,
        HI_YELLOW,
        HI_BLUE,
        HI_PURPLE,
        HI_CYAN,
        HI_WHITE
    }

}
