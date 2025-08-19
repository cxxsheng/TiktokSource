package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public final class CpuMonitorValue {
    public final long expiration;
    public final long threshold;

    public final long getExpiration() {
        return this.expiration;
    }

    public final long getThreshold() {
        return this.threshold;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CpuMonitorValue{threshold=");
        sb.append(this.threshold);
        sb.append(", expiration=");
        sb.append(this.expiration);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public CpuMonitorValue(long j, long j2) {
        this.threshold = j;
        this.expiration = j2;
    }
}
