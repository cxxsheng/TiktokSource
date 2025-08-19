package com.ss.android.excitingvideo.model;

/* loaded from: classes40.dex */
public class AdDownloadInfo {
    public long currBytes;
    public int percent;
    public long totalBytes;

    public long getCurrBytes() {
        return this.currBytes;
    }

    public int getPercent() {
        return this.percent;
    }

    public long getTotalBytes() {
        return this.totalBytes;
    }

    public AdDownloadInfo(long j, long j2) {
        this(j, j2, -1);
    }

    public AdDownloadInfo(long j, long j2, int i) {
        this.currBytes = j;
        this.totalBytes = j2;
        this.percent = i;
    }
}
