package com.bytedance.ies.bullet.kit.resourceloader;

import android.os.SystemClock;

/* loaded from: classes26.dex */
public final class TimeInterval {
    public final long LIZ;
    public long LIZIZ;

    public final long getTotalTime() {
        return SystemClock.uptimeMillis() - this.LIZ;
    }

    public TimeInterval() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.LIZ = jUptimeMillis;
        this.LIZIZ = jUptimeMillis;
    }

    public final long LIZ() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - this.LIZIZ;
        this.LIZIZ = jUptimeMillis;
        return j;
    }
}
