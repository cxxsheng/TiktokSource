package com.ss.byteaudiokit.type.stream;

/* loaded from: classes.dex */
public enum BAudioKitAudioStreamMixingPositionType {
    NONE(0),
    AUX_STREAM_MIXING_WITH_DEVICE_3A_BEFORE(1),
    AUX_STREAM_MIXING_WITH_DEVICE_3A_AFTER(2),
    AUX_STREAM_MIXING_WITH_DEVICE_RENDERING_BEFORE(4),
    AUX_STREAM_MIXING_WITH_SCREEN_3A_BEFORE(8);

    public final int value;

    public int value() {
        return this.value;
    }

    BAudioKitAudioStreamMixingPositionType(int i) {
        this.value = i;
    }
}
