package com.hihonor.mcs.media.datacenter.livephoto;

import java.io.InputStream;

/* loaded from: classes30.dex */
public class LivePhoto {
    public long duration = 1000;
    public int frameIndex;
    public InputStream photo;
    public long start;
    public InputStream video;
    public long videoLength;
    public long videoOffset;

    public long getDuration() {
        return this.duration;
    }

    public int getFrameIndex() {
        return this.frameIndex;
    }

    public InputStream getPhoto() {
        return this.photo;
    }

    public long getStart() {
        return this.start;
    }

    public InputStream getVideo() {
        return this.video;
    }

    public long getVideoLength() {
        return this.videoLength;
    }

    public long getVideoOffset() {
        return this.videoOffset;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public void setFrameIndex(int i) {
        this.frameIndex = i;
    }

    public void setPhoto(InputStream inputStream) {
        this.photo = inputStream;
    }

    public void setStart(long j) {
        this.start = j;
    }

    public void setVideo(InputStream inputStream) {
        this.video = inputStream;
    }

    public void setVideoLength(long j) {
        this.videoLength = j;
    }

    public void setVideoOffset(long j) {
        this.videoOffset = j;
    }
}
