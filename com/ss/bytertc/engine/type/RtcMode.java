package com.ss.bytertc.engine.type;

/* loaded from: classes.dex */
public enum RtcMode {
    RTC_MODE_GENERAL(0),
    RTC_MODE_LOCAL_AUDIO(1);

    public int value;

    public int value() {
        return this.value;
    }

    RtcMode(int i) {
        this.value = i;
    }
}
