package com.bytedance.ies.nlemedia;

/* loaded from: classes11.dex */
public enum NLESurfaceFlag {
    PREVIEW_DEFAULT(1),
    PREVIEW_EXTERNAL(2);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    NLESurfaceFlag(int i) {
        this.value = i;
    }
}
