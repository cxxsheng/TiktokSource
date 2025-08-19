package com.ss.byteaudiokit.type.stream;

/* loaded from: classes.dex */
public enum BAudioKitVoiceChangerEffectType {
    ORIGINAL(0),
    GIANT(1),
    CHIPMUNK(2),
    MINIONST(3),
    VIBRATO(4),
    ROBOT(5);

    public final int value;

    public int value() {
        return this.value;
    }

    BAudioKitVoiceChangerEffectType(int i) {
        this.value = i;
    }
}
