package com.ss.byteaudiokit.type.stream;

/* loaded from: classes.dex */
public enum BAudioKitAudioStreamProcessorPositionType {
    NONE(0),
    INPUT_STREAM_PROCESSOR_ENCODING_BEFORE(1),
    INPUT_STREAM_PROCESSOR_DECODING_AFTER(2),
    AUX_STREAM_PROCESSOR_DECODING_AFTER(3),
    AUX_STREAM_PROCESSOR_MIXING_AFTER(4);

    public final int value;

    public int value() {
        return this.value;
    }

    BAudioKitAudioStreamProcessorPositionType(int i) {
        this.value = i;
    }
}
