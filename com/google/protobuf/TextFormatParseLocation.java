package com.google.protobuf;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class TextFormatParseLocation {
    public static final TextFormatParseLocation EMPTY = new TextFormatParseLocation(-1, -1);
    public final int column;
    public final int line;

    public int getColumn() {
        return this.column;
    }

    public int getLine() {
        return this.line;
    }

    public int hashCode() {
        return Arrays.hashCode(new int[]{this.line, this.column});
    }

    public String toString() {
        return String.format("ParseLocation{line=%d, column=%d}", Integer.valueOf(this.line), Integer.valueOf(this.column));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextFormatParseLocation)) {
            return false;
        }
        TextFormatParseLocation textFormatParseLocation = (TextFormatParseLocation) obj;
        if (this.line == textFormatParseLocation.getLine() && this.column == textFormatParseLocation.getColumn()) {
            return true;
        }
        return false;
    }

    public TextFormatParseLocation(int i, int i2) {
        this.line = i;
        this.column = i2;
    }

    public static TextFormatParseLocation create(int i, int i2) {
        if (i == -1) {
            if (i2 == -1) {
                return EMPTY;
            }
        } else if (i >= 0 && i2 >= 0) {
            return new TextFormatParseLocation(i, i2);
        }
        throw new IllegalArgumentException(String.format("line and column values must be >= 0: line %d, column: %d", Integer.valueOf(i), Integer.valueOf(i2)));
    }
}
