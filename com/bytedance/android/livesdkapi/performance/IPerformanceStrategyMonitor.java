package com.bytedance.android.livesdkapi.performance;

import java.util.Map;

/* loaded from: classes8.dex */
public interface IPerformanceStrategyMonitor {
    void updatePerformanceExecuteMonitor(Map<String, String> map, int i);

    void updatePerformanceNotifyMonitor(Map<String, String> map, int i);
}
