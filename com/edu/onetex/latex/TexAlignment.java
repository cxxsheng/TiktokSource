package com.edu.onetex.latex;

/* loaded from: classes13.dex */
public enum TexAlignment {
    LEFT(0),
    RIGHT(1),
    CENTER(2),
    JUSTIFIED(5);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    TexAlignment(int i) {
        this.value = i;
    }
}
