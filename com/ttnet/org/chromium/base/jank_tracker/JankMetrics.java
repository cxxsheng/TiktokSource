package com.ttnet.org.chromium.base.jank_tracker;

/* loaded from: classes3.dex */
public class JankMetrics {
    public final long[] durationsNs;
    public final long[] jankBurstsNs;
    public final int skippedFrames;
    public final long[] timestampsNs;

    public JankMetrics(long[] jArr, long[] jArr2, long[] jArr3, int i) {
        this.timestampsNs = jArr;
        this.durationsNs = jArr2;
        this.jankBurstsNs = jArr3;
        this.skippedFrames = i;
    }
}
