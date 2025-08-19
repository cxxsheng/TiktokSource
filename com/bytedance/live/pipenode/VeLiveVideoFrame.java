package com.bytedance.live.pipenode;

import X.InterfaceC627340OcL;

/* loaded from: classes8.dex */
public final class VeLiveVideoFrame extends VeLiveFrame {
    @Override // com.bytedance.live.pipenode.VeLiveFrame
    public final boolean isVideo() {
        return true;
    }

    public final int LIZIZ() {
        return nativeGetVideoFrameHeight(this.mNativeVeLiveFrame);
    }

    public final int LIZLLL() {
        return nativeGetVideoFrameTexture(this.mNativeVeLiveFrame);
    }

    public final long LJ() {
        return nativeGetVideoFrameTimeStampUs(this.mNativeVeLiveFrame);
    }

    public final int LJFF() {
        return nativeGetVideoFrameWidth(this.mNativeVeLiveFrame);
    }

    public final boolean LJI() {
        return nativeIsOes(this.mNativeVeLiveFrame);
    }

    public final void LIZJ(float[] fArr) {
        nativeGetVideoFrameMatrix(this.mNativeVeLiveFrame, fArr);
    }

    public VeLiveVideoFrame(long j) {
        this.mNativeVeLiveFrame = j;
        createJNIVeLiveVideoFrame(j);
    }

    public static VeLiveVideoFrame LIZ(int[] iArr, boolean z, float[] fArr, int i, int i2, long j, InterfaceC627340OcL interfaceC627340OcL) {
        return new VeLiveVideoFrame(iArr, z, fArr, i, i2, j, interfaceC627340OcL);
    }

    public VeLiveVideoFrame(int[] iArr, boolean z, float[] fArr, int i, int i2, long j, InterfaceC627340OcL interfaceC627340OcL) {
        this.mReleaseCallback = interfaceC627340OcL;
        long jNativeCreateVideoFrame = VeLiveFrame.nativeCreateVideoFrame(iArr, z, fArr, i, i2, j, this);
        this.mNativeVeLiveFrame = jNativeCreateVideoFrame;
        createJNIVeLiveVideoFrame(jNativeCreateVideoFrame);
    }
}
