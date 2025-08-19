package com.ss.byteaudiokit.type.stream;

/* loaded from: classes.dex */
public enum BAudioKitAudioAuxStreamType {
    FILE(0),
    PCM_PULL(1),
    PCM_PUSH(2);

    public final int value;

    public int value() {
        return this.value;
    }

    BAudioKitAudioAuxStreamType(int i) {
        this.value = i;
    }
}
