package com.relax.runtime.gen;

/* loaded from: classes50.dex */
public class Timer {
    private native long nativeCreate(long j);

    private native void nativeDestroy(long j);

    private native void nativeclearInterval(long j, int i);

    private native void nativeclearTimeout(long j, int i);

    private native int nativesetInterval(long j, TimerCallback timerCallback, int i);

    private native int nativesetTimeout(long j, TimerCallback timerCallback, int i);
}
