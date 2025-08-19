package com.ss.android.vesdk.internal.jni;

/* loaded from: classes30.dex */
public class TERecDuetControlJNI {
    public static native int nativeClear(long j);

    public static native void nativeDestroy(long j);

    public static native int nativeSet(long j, String str, String str2, String str3);

    public static native int nativeSetDuetLayout(long j, int i);

    public static native int nativeSetImageDuration(long j, int i);

    public static native int nativeSetLoop(long j, boolean z);

    public static native int nativeSetSpeed(long j, float f);
}
