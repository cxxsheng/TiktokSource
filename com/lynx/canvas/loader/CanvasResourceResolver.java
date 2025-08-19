package com.lynx.canvas.loader;

import X.AbstractC2333941GHl;
import android.graphics.Bitmap;

/* loaded from: classes47.dex */
public class CanvasResourceResolver extends AbstractC2333941GHl {
    public final long LIZIZ;

    private native void nativeReject(String str, long j);

    private native void nativeResolveBytes(byte[] bArr, int i, int i2, long j);

    private native void nativeResolveImage(Bitmap bitmap, long j, boolean z);

    private native void nativeResolveStreamLoadData(byte[] bArr, int i, int i2, long j);

    private native void nativeResolveStreamLoadEnd(boolean z, String str, long j);

    private native void nativeResolveStreamLoadStart(int i, long j);

    private native void nativeResolveText(String str, long j);

    public CanvasResourceResolver(long j) {
        this.LIZIZ = j;
    }

    public final void LJFF(int i) {
        nativeResolveStreamLoadStart(i, this.LIZIZ);
    }

    public final void LIZ(String str) {
        if (this.LIZ == ResolverStatus.PENDING) {
            nativeReject(str, this.LIZIZ);
        }
        this.LIZ = ResolverStatus.REJECTED;
    }

    public final void LIZIZ(Bitmap bitmap) {
        if (this.LIZ == ResolverStatus.PENDING) {
            nativeResolveImage(bitmap, this.LIZIZ, bitmap.isPremultiplied());
        }
        this.LIZ = ResolverStatus.RESOLVED;
    }

    public final void LJ(String str, boolean z) {
        nativeResolveStreamLoadEnd(z, str, this.LIZIZ);
    }

    public final void LIZLLL(int i, int i2, byte[] bArr) {
        nativeResolveStreamLoadData(bArr, i, i2, this.LIZIZ);
    }

    public final void LIZJ(byte[] bArr, int i, int i2) {
        if (this.LIZ == ResolverStatus.PENDING) {
            nativeResolveBytes(bArr, i, i2, this.LIZIZ);
        }
        this.LIZ = ResolverStatus.RESOLVED;
    }
}
