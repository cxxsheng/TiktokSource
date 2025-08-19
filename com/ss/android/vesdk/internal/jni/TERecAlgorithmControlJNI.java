package com.ss.android.vesdk.internal.jni;

import com.ss.android.vesdk.listener.VEAlgorithmResultCallback;

/* loaded from: classes30.dex */
public class TERecAlgorithmControlJNI {
    public static native int addAlgorithm(long j, long j2);

    public static native long addEffectAlgorithmCallback(long j, VEAlgorithmResultCallback vEAlgorithmResultCallback);

    public static native void nativeDestroy(long j);

    public static native int removeAlgorithm(long j, int i);

    public static native int removeEffectAlgorithmCallback(long j, long j2);

    public static native int updateAlgorithm(long j, int i, long j2);
}
