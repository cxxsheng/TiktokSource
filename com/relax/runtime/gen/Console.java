package com.relax.runtime.gen;

/* loaded from: classes50.dex */
public class Console {
    private native long nativeCreate(long j);

    private native void nativeDestroy(long j);

    private native void nativeerror(long j, Object obj);

    private native void nativeinfo(long j, Object obj);

    private native void nativelog(long j, Object obj);

    private native void nativeprofile(long j, String str);

    private native void nativeprofileEnd(long j);

    private native void nativewarn(long j, Object obj);
}
