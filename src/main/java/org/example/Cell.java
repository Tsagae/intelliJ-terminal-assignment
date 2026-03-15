package org.example;

public class Cell {
    private Attributes attributes;
    private char content;

    public Cell(Attributes attributes, char content) {
        this.attributes = attributes;
        this.content = content;
    }

    public char getContent() {
        return content;
    }

    public void setContent(char content) {
        this.content = content;
    }

    public Attributes getAttributes() {
        return attributes;
    }

    public void setAttributes(Attributes attributes) {
        this.attributes = attributes;
    }
}
