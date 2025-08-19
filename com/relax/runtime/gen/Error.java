package com.relax.runtime.gen;

/* loaded from: classes50.dex */
public class Error {
    private native long nativeCreate(long j);

    private native void nativeDestroy(long j);

    private native void nativesetOnRtsExceptionListener(long j, RtsExceptionCallback rtsExceptionCallback);
}
