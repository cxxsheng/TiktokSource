package com.bytedance.ug.sdk.luckydog.api.stage;

/* loaded from: classes37.dex */
public enum LuckyActivityBlockStage {
    PLAYED(1),
    NOT_PLAY(0),
    UNKNOWN(-1);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    LuckyActivityBlockStage(int i) {
        this.value = i;
    }
}
