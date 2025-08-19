package com.lynx.skity;

import X.C2353731Gy8;
import com.lynx.skity.SkityPath;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes48.dex */
public class SkityPath {
    private native void nativeClose(long j);

    private native void nativeCubicTo(long j, float f, float f2, float f3, float f4, float f5, float f6);

    private native long nativeInit();

    private native long nativeInitByPath(long j);

    private native void nativeLineTo(long j, float f, float f2);

    private native void nativeMoveTo(long j, float f, float f2);

    private native void nativeQuadTo(long j, float f, float f2, float f3, float f4);

    private native void nativeRCubicTo(long j, float f, float f2, float f3, float f4, float f5, float f6);

    private native void nativeRLineTo(long j, float f, float f2);

    private native void nativeRMoveTo(long j, float f, float f2);

    private native void nativeRQuadTo(long j, float f, float f2, float f3, float f4);

    public static native void nativeRelease(long j);

    private native void nativeTransform(long j, float[] fArr);

    public SkityPath() {
        final long jNativeInit = nativeInit();
        new C2353731Gy8(this, new Runnable(jNativeInit) { // from class: X.1Gqp
            public CallbackRunnable _d_p;
            public long a;

            @Override // java.lang.Runnable
            public final void run() {
                long j = this.a;
                if (j == 0) {
                    return;
                }
                SkityPath.nativeRelease(j);
                this.a = 0L;
            }

            {
                this.a = jNativeInit;
            }
        }, false);
    }
}
