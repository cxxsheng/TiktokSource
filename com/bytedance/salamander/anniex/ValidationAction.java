package com.bytedance.salamander.anniex;

/* loaded from: classes49.dex */
public enum ValidationAction {
    Exception(0),
    Discard(1),
    CutOff(2),
    None(3);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    ValidationAction(long j) {
        this.value = j;
    }
}
