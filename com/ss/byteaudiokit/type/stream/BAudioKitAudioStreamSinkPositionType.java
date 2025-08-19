package com.ss.byteaudiokit.type.stream;

/* loaded from: classes.dex */
public enum BAudioKitAudioStreamSinkPositionType {
    NONE(0),
    INPUT_STREAM_SINK_ENCODING_BEFORE(1),
    INPUT_STREAM_SINK_ENCODING_AFTER(2),
    INPUT_STREAM_SINK_ENCODING_BEFORE_AND_AFTER(3),
    OUTPUT_STREAM_SINK_DECODING_AFTER(4),
    AUX_STREAM_SINK_DECODING_AFTER(5),
    AUX_STREAM_SINK_MIXING_AFTER(6);

    public final int value;

    public int value() {
        return this.value;
    }

    BAudioKitAudioStreamSinkPositionType(int i) {
        this.value = i;
    }
}
