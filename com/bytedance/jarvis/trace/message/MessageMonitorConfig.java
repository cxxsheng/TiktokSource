package com.bytedance.jarvis.trace.message;

import com.bytedance.jarvis.base.monitor.MonitorConfig;

/* loaded from: classes21.dex */
public class MessageMonitorConfig extends MonitorConfig {
    public long durationThresholdMs;
    public boolean withStackTrace;

    public long getDurationThresholdMs() {
        return this.durationThresholdMs;
    }

    public boolean isWithStackTrace() {
        return this.withStackTrace;
    }

    public void setDurationThresholdMs(long j) {
        this.durationThresholdMs = j;
    }

    public void setWithStackTrace(boolean z) {
        this.withStackTrace = z;
    }
}
