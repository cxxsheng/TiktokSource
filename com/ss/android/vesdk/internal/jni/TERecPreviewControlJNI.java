package com.ss.android.vesdk.internal.jni;

import android.view.Surface;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.vesdk.VECameraFrameTime;
import com.ss.android.vesdk.listener.VEGetFrameCallback;
import com.ss.android.vesdk.listener.VERenderFrameCallback;
import com.ss.android.vesdk.listener.VERetCallback;
import com.ss.android.vesdk.model.VERecPreviewPerfData;

/* loaded from: classes30.dex */
public class TERecPreviewControlJNI {
    public static native int clearDisplayColor(long j, float f, float f2, float f3, float f4);

    public static native VECameraFrameTime getCameraPerformanceData(long j);

    public static native VERecPreviewPerfData getLastPerformanceData(long j);

    public static native int getPreviewFrame(long j, long j2, VEGetFrameCallback vEGetFrameCallback);

    public static native void nativeDestroy(long j);

    public static native int[] nativeGetSurfaceOriginSize(long j);

    public static native int postOnRenderThread(long j, int i, int i2, float f, boolean z);

    public static native int renderFrame(long j, long j2, VEFrame vEFrame, VEGetFrameCallback vEGetFrameCallback);

    public static native void resetCameraPerformanceData(long j);

    public static native int setDisplay(long j, int i, Surface surface, VERetCallback vERetCallback);

    public static native int setPreviewSettings(long j, long j2);

    public static native int setRenderFrameCallback(long j, long j2, VERenderFrameCallback vERenderFrameCallback);
}
