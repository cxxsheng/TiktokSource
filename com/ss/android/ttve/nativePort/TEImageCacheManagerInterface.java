package com.ss.android.ttve.nativePort;

import X.C0SDV;

/* loaded from: classes10.dex */
public class TEImageCacheManagerInterface {
    public long mHandle;

    private native void nativeAsynDecodeImage(long j, String str);

    private native long nativeCreateImageCacheManagerHandle(String str, boolean z, boolean z2, int i, int i2, int i3, int i4);

    private native void nativeDestroy(long j);

    private native void nativeReplacePathList(long j, String[] strArr, int[] iArr, int[] iArr2);

    private native void nativeclearPathList(long j);

    static {
        TENativeLibsLoader.loadImage();
    }

    public long getNativeHandle() {
        return this.mHandle;
    }

    public synchronized void clearPathList() {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        nativeclearPathList(j);
    }

    public synchronized void destroy() {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        nativeDestroy(j);
        this.mHandle = 0L;
    }

    public synchronized void asynDecodeImage(String str) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        nativeAsynDecodeImage(j, str);
    }

    public synchronized void replacePathList(C0SDV[] c0sdvArr) {
        if (this.mHandle != 0 && c0sdvArr.length != 0) {
            String[] strArr = new String[c0sdvArr.length];
            int[] iArr = new int[c0sdvArr.length];
            int[] iArr2 = new int[c0sdvArr.length];
            for (int i = 0; i != c0sdvArr.length; i++) {
                strArr[i] = c0sdvArr[i].LIZJ;
                C0SDV c0sdv = c0sdvArr[i];
                iArr[i] = c0sdv.LIZ;
                iArr2[i] = c0sdv.LIZIZ;
            }
            nativeReplacePathList(this.mHandle, strArr, iArr, iArr2);
        }
    }

    private synchronized long createImageCacheManagerHandle(String str, boolean z, boolean z2, int i, int i2, int i3, int i4) {
        return nativeCreateImageCacheManagerHandle(str, z, z2, i, i2, i3, i4);
    }

    public static synchronized TEImageCacheManagerInterface createImageCacheManager(String str, boolean z, boolean z2, int i, int i2, int i3, int i4) {
        TEImageCacheManagerInterface tEImageCacheManagerInterface;
        tEImageCacheManagerInterface = new TEImageCacheManagerInterface();
        tEImageCacheManagerInterface.mHandle = tEImageCacheManagerInterface.createImageCacheManagerHandle(str, z, z2, i, i2, i3, i4);
        return tEImageCacheManagerInterface;
    }
}
