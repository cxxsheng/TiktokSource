package com.bytedance.common.jato.views.fps;

/* loaded from: classes41.dex */
public class FPSUtils {
    public long[] mFpsBuffer;
    public int mFrameSize;
    public int mIdx;

    public int getIndex() {
        return this.mIdx;
    }

    public float getFPS() {
        long[] jArr = this.mFpsBuffer;
        int i = this.mIdx;
        int i2 = this.mFrameSize;
        return 1000.0f / ((jArr[((i + i2) - 1) % i2] - jArr[i]) / (i2 - 1));
    }

    public FPSUtils(int i) {
        this.mFrameSize = i;
        this.mFpsBuffer = new long[i];
    }

    public void addFrame(long j) {
        long[] jArr = this.mFpsBuffer;
        int i = this.mIdx;
        jArr[i] = j;
        this.mIdx = (i + 1) % this.mFrameSize;
    }
}
