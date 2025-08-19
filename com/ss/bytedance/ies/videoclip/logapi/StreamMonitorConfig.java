package com.ss.bytedance.ies.videoclip.logapi;

/* loaded from: classes8.dex */
public final class StreamMonitorConfig {
    public boolean enableStreamMonitor;
    public long streamMonitorInterval = 5000;

    public final boolean getEnableStreamMonitor() {
        return this.enableStreamMonitor;
    }

    public final long getStreamMonitorInterval() {
        return this.streamMonitorInterval;
    }

    public final void setEnableStreamMonitor(boolean z) {
        this.enableStreamMonitor = z;
    }

    public final void setStreamMonitorInterval(long j) {
        this.streamMonitorInterval = j;
    }
}
