package com.ss.bytertc.engine.data;

/* loaded from: classes.dex */
public enum EarMonitorAudioFilter {
    NONE(1),
    REUSE_AUDIO_PROCESSING(32768);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == NONE) {
            return "kEarMonitorAudioFilterNone";
        }
        return "kEarMonitorAudioFilterReuseAudioProcessing";
    }

    public static EarMonitorAudioFilter fromId(int i) {
        for (EarMonitorAudioFilter earMonitorAudioFilter : values()) {
            if (earMonitorAudioFilter.value() == i) {
                return earMonitorAudioFilter;
            }
        }
        return null;
    }

    EarMonitorAudioFilter(int i) {
        this.value = i;
    }
}
