package com.lynx.skity;

import android.view.Surface;

/* loaded from: classes12.dex */
public class SkitySurfaceCanvas extends SkityCanvas {
    private native long nativeCreateSP();

    private native void nativeDestroySP(long j);

    private native long nativeGetPointer(long j);

    private native void nativeOnFlush(long j);

    private native void nativeOnSurfaceChanged(long j, Surface surface, int i, int i2);

    private native void nativeOnSurfaceCreated(long j, Surface surface);

    private native void nativeOnSurfaceDestroyed(long j);

    public SkitySurfaceCanvas() {
        nativeCreateSP();
    }
}
