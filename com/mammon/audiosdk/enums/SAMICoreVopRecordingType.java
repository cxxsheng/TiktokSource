package com.mammon.audiosdk.enums;

/* loaded from: classes3.dex */
public enum SAMICoreVopRecordingType {
    PCM_S16(0),
    FILE(1),
    INTERNAL(2);

    public int value;

    public int getValue() {
        return this.value;
    }

    SAMICoreVopRecordingType(int i) {
        this.value = i;
    }
}
