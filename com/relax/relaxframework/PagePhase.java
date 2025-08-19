package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum PagePhase {
    EnterForeground(1),
    EnterBackground(2),
    Destroy(3);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    PagePhase(int i) {
        this.value = i;
    }
}
