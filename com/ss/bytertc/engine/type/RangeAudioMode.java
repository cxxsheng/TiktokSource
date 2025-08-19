package com.ss.bytertc.engine.type;

/* loaded from: classes.dex */
public enum RangeAudioMode {
    RANGE_AUDIO_MODE_UNDEFINED(0),
    RANGE_AUDIO_MODE_TEAM(1),
    RANGE_AUDIO_MODE_WORLD(2);

    public int value;

    public int value() {
        return this.value;
    }

    RangeAudioMode(int i) {
        this.value = i;
    }
}
