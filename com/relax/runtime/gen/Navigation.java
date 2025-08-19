package com.relax.runtime.gen;

/* loaded from: classes50.dex */
public class Navigation {
    private native long nativeCreate(long j);

    private native void nativeDestroy(long j);

    private native void nativegoBack(long j);

    private native void nativegoTo(long j, String str);

    private native void nativenavigate(long j, String str, Object obj);

    private native void nativepush(long j, String str, Object obj);

    private native void nativereplace(long j, String str, Object obj);
}
