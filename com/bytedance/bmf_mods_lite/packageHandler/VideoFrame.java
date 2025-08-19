package com.bytedance.bmf_mods_lite.packageHandler;

import X.C2304801F3j;

/* loaded from: classes47.dex */
public class VideoFrame {
    public long LIZ;

    private native int nativeBmfVideoFrameClearData(long j);

    private native long nativeCreateBmfVideoFrame();

    private native int nativeGetBmfVideoFrameFormat(long j);

    private native int nativeGetBmfVideoFrameHeight(long j);

    private native int nativeGetBmfVideoFrameTexture(long j);

    private native int nativeGetBmfVideoFrameWidth(long j);

    private native void nativeReleaseBmfVideoFrame(long j);

    private native int nativeSetBmfVideoFrame(long j, int i, int i2, int i3, int i4, int i5);

    public final void finalize() {
        long j = this.LIZ;
        if (j != 0) {
            nativeReleaseBmfVideoFrame(j);
            this.LIZ = 0L;
        }
    }

    public VideoFrame() {
        boolean z = C2304801F3j.LIZIZ;
        if (!C2304801F3j.LIZIZ) {
            return;
        }
        this.LIZ = nativeCreateBmfVideoFrame();
    }

    public final int LIZ() {
        long j = this.LIZ;
        if (j == 0) {
            return -100010;
        }
        return nativeGetBmfVideoFrameTexture(j);
    }

    public final void LIZIZ(int i, int i2, int i3, int i4, int i5) {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        nativeSetBmfVideoFrame(j, i, i2, i3, i4, i5);
    }
}
