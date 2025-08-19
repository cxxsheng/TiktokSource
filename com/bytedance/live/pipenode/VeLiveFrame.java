package com.bytedance.live.pipenode;

import X.InterfaceC627340OcL;
import android.util.AndroidRuntimeException;

/* loaded from: classes8.dex */
public abstract class VeLiveFrame {
    public static int VeLiveFrameTypeAudio = 1;
    public static int VeLiveFrameTypePlatform = 2;
    public static int VeLiveFrameTypeVideo;
    public long mJNIVeLiveFrame;
    public long mNativeVeLiveFrame;
    public InterfaceC627340OcL mReleaseCallback;
    public boolean mValid;

    public static native long nativeCreateVideoFrame(int[] iArr, boolean z, float[] fArr, int i, int i2, long j, VeLiveFrame veLiveFrame);

    private native long nativeReleaseVeLiveVideoFrame(long j, long j2);

    public abstract boolean isVideo();

    public native long nativeCreateJNIVeLiveVideoFrame(long j);

    public native String nativeGetExtra(long j);

    public native int nativeGetVideoFrameHeight(long j);

    public native void nativeGetVideoFrameMatrix(long j, float[] fArr);

    public native int nativeGetVideoFrameTexture(long j);

    public native long nativeGetVideoFrameTimeStampUs(long j);

    public native int nativeGetVideoFrameWidth(long j);

    public native boolean nativeIsOes(long j);

    public native void nativeSetExtra(long j, String str);

    public long getJNIVeLiveFrame() {
        return this.mJNIVeLiveFrame;
    }

    public long getNativeVeLiveFrame() {
        return this.mNativeVeLiveFrame;
    }

    public void onRelease() {
        InterfaceC627340OcL interfaceC627340OcL = this.mReleaseCallback;
        if (interfaceC627340OcL != null) {
            interfaceC627340OcL.onRelease();
        }
    }

    public synchronized void release() {
        this.mValid = false;
        nativeReleaseVeLiveVideoFrame(this.mJNIVeLiveFrame, this.mNativeVeLiveFrame);
    }

    public void createJNIVeLiveVideoFrame(long j) {
        boolean z;
        long jNativeCreateJNIVeLiveVideoFrame = nativeCreateJNIVeLiveVideoFrame(j);
        this.mJNIVeLiveFrame = jNativeCreateJNIVeLiveVideoFrame;
        if (jNativeCreateJNIVeLiveVideoFrame != 0) {
            z = true;
        } else {
            z = false;
        }
        this.mValid = z;
    }

    public static VeLiveFrame createFrame(int i, long j) {
        if (i == VeLiveFrameTypeVideo) {
            return new VeLiveVideoFrame(j);
        }
        if (i == VeLiveFrameTypeAudio) {
            return new VeLiveAudioFrame(0);
        }
        throw new AndroidRuntimeException("BUG Wrong Type");
    }
}
