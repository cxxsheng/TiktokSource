package com.bytedance.scalpel.bigjank;

/* loaded from: classes21.dex */
public enum HighFreqRefreshType {
    INVALIDATE(0),
    REQUEST_LAYOUT(1);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    HighFreqRefreshType(int i) {
        this.value = i;
    }
}
