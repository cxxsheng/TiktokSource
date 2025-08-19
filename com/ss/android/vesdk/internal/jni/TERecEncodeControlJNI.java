package com.ss.android.vesdk.internal.jni;

import com.ss.android.vesdk.listener.VERetCallback;
import com.ss.android.vesdk.model.VERecPerformanceData;

/* loaded from: classes30.dex */
public class TERecEncodeControlJNI {
    public static native String[] getRecordedVideoPaths(long j);

    public static native int nativeChangeVideoEncodeSettings(long j, long j2);

    public static native int nativeDelRecordedClip(long j, long j2);

    public static native void nativeDestroy(long j);

    public static native VERecPerformanceData nativeGetLastPerformanceData(long j);

    public static native void nativeGetRecordDraft(long j, long j2);

    public static native int nativeGetRecordStatus(long j);

    public static native int nativeGetRecordedClipCount(long j);

    public static native long nativeGetRecordedDurationInUS(long j, int i);

    public static native int nativeLoadDraft(long j, long j2);

    public static native int nativeRefreshMotionPhoto(long j);

    public static native int nativeUpdateRecordWorkspace(long j, String str);

    public static native int startRecord(long j, long j2, VERetCallback vERetCallback);

    public static native int stopRecord(long j, VERetCallback vERetCallback);
}
