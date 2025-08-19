package com.ss.android.vesdk.internal.jni;

import android.view.Surface;
import com.ss.android.vesdk.listener.VERetCallback;

/* loaded from: classes30.dex */
public class TERecPlayControlJNI {
    public static native void nativeDestroy(long j);

    public static native int nativeEnableFollowingShotWindowLoopPlayWhenRecord(long j, boolean z);

    public static native int nativeInitFollowingShotWindow(long j, String str, long j2, long j3);

    public static native int nativeNotifyFollowShotSurfaceChanged(long j, Surface surface, int i, int i2, boolean z);

    public static native int nativeSetFollowShotDisplayDegree(long j, int i);

    public static native int nativeSetFollowingShotWindowsBackground(long j, int i, int i2, int i3, int i4);

    public static native int nativeSetVolume(long j, long j2);

    public static native int nativeStartFollowingShotPreview(long j);

    public static native int nativeStopFollowShowRender(long j, boolean z);

    public static native int nativeStopFollowingShotPreview(long j);

    public static native int pausePrePlay(long j);

    public static native int startPrePlay(long j, long j2);

    public static native int stopPrePlay(long j, long j2, VERetCallback vERetCallback);
}
