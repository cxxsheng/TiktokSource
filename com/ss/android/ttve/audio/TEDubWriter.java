package com.ss.android.ttve.audio;

import X.InterfaceC1765090vvM;

/* loaded from: classes30.dex */
public class TEDubWriter implements InterfaceC1765090vvM {
    public final long LIZ = nativeCreate();
    public long LIZIZ;

    public native int nativeAddPCMData(long j, byte[] bArr, int i);

    public native int nativeCloseWavFile(long j);

    public native long nativeCreate();

    public native void nativeDestroy(long j);

    public native long nativeGetCurrentTime(long j);

    public native int nativeInitWavFile(long j, String str, int i, int i2, double d, int i3, int i4);
}
