package com.ss.bytertc.engine.live;

/* loaded from: classes8.dex */
public enum MixedStreamPushTargetType {
    PUSH_TO_CDN(0),
    PUSH_TO_WTN(1);

    public int targetType;

    public int value() {
        return this.targetType;
    }

    MixedStreamPushTargetType(int i) {
        this.targetType = i;
    }
}
