package com.googlecode.mp4parser.authoring;

/* loaded from: classes41.dex */
public class Edit {
    public double mediaRate;
    public long mediaTime;
    public double segmentDuration;
    public long timeScale;

    public double getMediaRate() {
        return this.mediaRate;
    }

    public long getMediaTime() {
        return this.mediaTime;
    }

    public double getSegmentDuration() {
        return this.segmentDuration;
    }

    public long getTimeScale() {
        return this.timeScale;
    }

    public Edit(long j, long j2, double d, double d2) {
        this.timeScale = j2;
        this.segmentDuration = d2;
        this.mediaTime = j;
        this.mediaRate = d;
    }
}
