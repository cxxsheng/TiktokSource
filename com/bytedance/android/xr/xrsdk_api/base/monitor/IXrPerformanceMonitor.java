package com.bytedance.android.xr.xrsdk_api.base.monitor;

import android.app.Activity;

/* loaded from: classes31.dex */
public interface IXrPerformanceMonitor {
    Activity getTopValidActivity();

    void startMonitorCpuRate(XrPerformanceCallback xrPerformanceCallback);

    void startMonitorFps(long j, XrPerformanceCallback xrPerformanceCallback);
}
