package com.ss.avframework.opengl;

/* loaded from: classes8.dex */
public class GlRenderDrawer {
    public long mNativeObj;

    private native long nativeCreateRender(boolean z);

    private native boolean nativeDrawOes(long j, int i, float[] fArr, float[] fArr2, int i2, int i3, int i4, int i5);

    private native boolean nativeDrawRectangle(long j, int i, int i2, int i3, int i4);

    private native boolean nativeDrawRgb(long j, int i, float[] fArr, float[] fArr2, int i2, int i3, int i4, int i5);

    private native boolean nativeDrawYuv(long j, int[] iArr, float[] fArr, float[] fArr2, int i, int i2, int i3, int i4, int i5);

    private native void nativeRelease(long j);

    public void finalize() {
        release();
    }

    public GlRenderDrawer() {
        this(false);
    }

    public void release() {
        long j = this.mNativeObj;
        if (j != 0) {
            nativeRelease(j);
        }
        this.mNativeObj = 0L;
    }

    public GlRenderDrawer(boolean z) {
        this.mNativeObj = nativeCreateRender(z);
    }

    public boolean drawRectangle(int i, int i2, int i3, int i4) {
        return nativeDrawRectangle(this.mNativeObj, i, i2, i3, i4);
    }

    public boolean drawOes(int i, float[] fArr, float[] fArr2, int i2, int i3, int i4, int i5) {
        return nativeDrawOes(this.mNativeObj, i, fArr, fArr2, i2, i3, i4, i5);
    }

    public boolean drawRgb(int i, float[] fArr, float[] fArr2, int i2, int i3, int i4, int i5) {
        return nativeDrawRgb(this.mNativeObj, i, fArr, fArr2, i2, i3, i4, i5);
    }

    public boolean drawYuv(int[] iArr, float[] fArr, float[] fArr2, int i, int i2, int i3, int i4, int i5) {
        return nativeDrawYuv(this.mNativeObj, iArr, fArr, fArr2, i, i2, i3, i4, i5);
    }
}
