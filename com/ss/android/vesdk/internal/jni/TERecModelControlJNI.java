package com.ss.android.vesdk.internal.jni;

/* loaded from: classes30.dex */
public class TERecModelControlJNI {
    public static native int nativeAddTrackFilter(long j, String str, int i, long j2, int i2, int i3);

    public static native int nativeAlignTo(long j, String str, int i, String str2, int i2);

    public static native int nativeDeleteKeyFrame(long j, long j2, String str);

    public static native void nativeDestroy(long j);

    public static native int nativeHotUpdate(long j);

    public static native int nativeInsertClip(long j, long j2, String str, long j3, long j4);

    public static native int nativeInsertTrack(long j, long j2, int i);

    public static native int nativeRemoveClip(long j, String str);

    public static native int nativeRemoveTrack(long j, String str);

    public static native int nativeRemoveTrackFilter(long j, int i);

    public static native int nativeResetKeyFrame(long j, long[] jArr, String str);

    public static native int nativeRestore(long j, long j2);

    public static native int nativeSetKeyFrame(long j, long j2, String str);

    public static native int nativeSetTrackLayer(long j, String str, int i);

    public static native int nativeUpdateClip(long j, long j2);

    public static native int nativeUpdateClipSeqInOut(long j, String str, long j2, long j3);

    public static native int nativeUpdateTrack(long j, long j2, String str);

    public static native int nativeUpdateTrackFilterParam(long j, int i, long j2);

    public static native int nativeUpdateTrackFilterTime(long j, int i, int i2, int i3);
}
