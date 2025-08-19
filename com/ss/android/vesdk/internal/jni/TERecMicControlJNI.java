package com.ss.android.vesdk.internal.jni;

/* loaded from: classes30.dex */
public class TERecMicControlJNI {
    public static native void nativeDestroy(long j);

    public static native int nativeSetMicSettings(long j, long j2);

    public static native int nativeStartAudioStream(long j);

    public static native int nativeStopAudioStream(long j);

    public static native int setAudioInputStream(long j, long j2);
}
