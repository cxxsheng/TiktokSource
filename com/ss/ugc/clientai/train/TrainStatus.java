package com.ss.ugc.clientai.train;

/* loaded from: classes36.dex */
public enum TrainStatus {
    Unchanged(1),
    Success(0),
    ErrorUnknown(-1),
    ErrorEngine(-2),
    UnsupportModel(-3);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    TrainStatus(int i) {
        this.value = i;
    }
}
