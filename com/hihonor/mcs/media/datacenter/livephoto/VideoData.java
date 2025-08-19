package com.hihonor.mcs.media.datacenter.livephoto;

/* loaded from: classes30.dex */
public class VideoData {
    public long duration;
    public final int frameCount;
    public String mimeType;
    public int rotation;

    public long getDuration() {
        return this.duration;
    }

    public int getFrameCount() {
        return this.frameCount;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public int getRotation() {
        return this.rotation;
    }

    public VideoData setDuration(long j) {
        this.duration = j;
        return this;
    }

    public VideoData(long j, int i, int i2, String str) {
        this.duration = j;
        this.rotation = i;
        this.frameCount = i2;
        this.mimeType = str;
    }
}
