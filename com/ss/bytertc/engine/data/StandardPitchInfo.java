package com.ss.bytertc.engine.data;

/* loaded from: classes50.dex */
public class StandardPitchInfo {
    public int duration;
    public int pitch;
    public int startTime;

    public static StandardPitchInfo create(int i, int i2, int i3) {
        return new StandardPitchInfo(i, i2, i3);
    }

    public StandardPitchInfo(int i, int i2, int i3) {
        this.startTime = i;
        this.duration = i2;
        this.pitch = i3;
    }
}
