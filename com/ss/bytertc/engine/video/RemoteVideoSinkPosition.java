package com.ss.bytertc.engine.video;

/* loaded from: classes8.dex */
public enum RemoteVideoSinkPosition {
    AFTER_DECODER(0),
    AFTER_POST_PROCESS(1);

    public int value;

    public int getValue() {
        return this.value;
    }

    public static RemoteVideoSinkPosition convertFromInt(int i) {
        return values()[i];
    }

    RemoteVideoSinkPosition(int i) {
        this.value = i;
    }
}
