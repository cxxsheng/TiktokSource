package com.bytedance.android.livesdkapi.performance;

import java.util.Map;

/* loaded from: classes8.dex */
public abstract class BasePerformanceStrategyTask {
    public abstract boolean onTriggerDegrade(int i, Map<String, String> map, IPerformanceStrategyMonitor iPerformanceStrategyMonitor);

    public abstract boolean onTriggerEnhance(int i, Map<String, String> map, IPerformanceStrategyMonitor iPerformanceStrategyMonitor);

    public abstract void onTriggerOrigin(Map<String, String> map, IPerformanceStrategyMonitor iPerformanceStrategyMonitor);
}
