package com.bytedance.android.shopping.api;

/* loaded from: classes38.dex */
public interface IMonitorService {
    void startExceptionMonitor(String str);

    void startFpsMonitor(String str);

    void startPerformanceMonitor(String str);

    void stopExceptionMonitor(String str);

    void stopFpsMonitor(String str);

    void stopPerformanceMonitor(String str);
}
