package com.ss.android.ugc.nimbleworker.scheduler.session;

/* loaded from: classes21.dex */
public enum SessionStrategyType {
    AVOID(1),
    OVERRIDE(2);

    public final int value;

    public int getValue() {
        return this.value;
    }

    SessionStrategyType(int i) {
        this.value = i;
    }
}
