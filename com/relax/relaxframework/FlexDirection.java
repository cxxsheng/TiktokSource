package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum FlexDirection {
    Column(0),
    Row(1),
    RowReverse(2),
    ColumnReverse(3);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    FlexDirection(int i) {
        this.value = i;
    }
}
