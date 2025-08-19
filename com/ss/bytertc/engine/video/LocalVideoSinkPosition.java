package com.ss.bytertc.engine.video;

/* loaded from: classes4.dex */
public enum LocalVideoSinkPosition {
    AFTER_CAPTURE(0),
    AFTER_PREPROCESS(1);

    public int value;

    public int getValue() {
        return this.value;
    }

    public static LocalVideoSinkPosition convertFromInt(int i) {
        return values()[i];
    }

    LocalVideoSinkPosition(int i) {
        this.value = i;
    }
}
