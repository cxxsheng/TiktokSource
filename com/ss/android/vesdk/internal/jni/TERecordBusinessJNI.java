package com.ss.android.vesdk.internal.jni;

import com.ss.android.vesdk.EventTrace;
import com.ss.android.vesdk.FluencyTrackingCallback;
import com.ss.android.vesdk.VERecorderCommonCallBack;
import com.ss.android.vesdk.listener.VERetCallback;
import java.util.HashMap;

/* loaded from: classes30.dex */
public class TERecordBusinessJNI {
    public static native long addCommonCallBack(long j, VERecorderCommonCallBack vERecorderCommonCallBack);

    public static native long createNativeInstance();

    public static native long createNativeInstanceByHandle(long j);

    public static native int destroyNativeInstance(long j);

    public static native long getAlgorithmControl(long j);

    public static native long getCameraHandler(long j);

    public static native long getDuetControl(long j);

    public static native long getEffectControl(long j);

    public static native HashMap<String, EventTrace> getEventTraceByScene(long j, String str);

    public static native long getMicControl(long j);

    public static native long getModelControl(long j);

    public static native long getMotionPhotoControl(long j);

    public static native long getPlayControl(long j);

    public static native long getPreviewControl(long j);

    public static native long getRecordControl(long j);

    public static native long getScanControl(long j);

    public static native int init(long j, long j2);

    public static native int nativeReleaseGPUResources(long j, VERetCallback vERetCallback);

    public static native int pause(long j);

    public static native void removeCommonCallBack(long j, long j2);

    public static native int resume(long j);

    public static native void setRecordMode(long j, int i);

    public static native int start(long j);

    public static native boolean startFluencyTracking(long j, String str, boolean z);

    public static native int stop(long j);

    public static native boolean stopFluencyTracking(long j, String str, FluencyTrackingCallback fluencyTrackingCallback);

    public static native int uninit(long j);
}
