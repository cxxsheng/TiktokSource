package com.ss.android.ttve.nativePort;

import com.ss.android.ttve.model.VEFrame;

/* loaded from: classes30.dex */
public final class TEUtils {
    public static native long nativeCreateNativeFrame(VEFrame vEFrame);

    public static native long nativeGetPThreadId();

    public static native void nativeHookImageCopy();

    public static native void nativeSetEncodeThreadId(long j);

    public static native int nativeTransPixels2Bitmap(byte[] bArr, int i, int i2);

    public static native boolean nativeTryExecute(Runnable runnable);
}
