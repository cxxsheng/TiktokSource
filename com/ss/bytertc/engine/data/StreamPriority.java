package com.ss.bytertc.engine.data;

/* loaded from: classes45.dex */
public enum StreamPriority {
    STREAM_PRIORITY_LOW(0),
    STREAM_PRIORITY_MEDIAM(1),
    STREAM_PRIORITY_HIGH(2);

    public int value;

    public int value() {
        return this.value;
    }

    public static StreamPriority fromId(int i) {
        for (StreamPriority streamPriority : values()) {
            if (streamPriority.value() == i) {
                return streamPriority;
            }
        }
        return null;
    }

    StreamPriority(int i) {
        this.value = i;
    }
}
