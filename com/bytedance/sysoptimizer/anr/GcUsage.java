package com.bytedance.sysoptimizer.anr;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes48.dex */
public class GcUsage {
    public long blockingGcCountRateHistogram;
    public long blockingGcCountTotal;
    public long blockingGcTimeTotal;
    public long bytesAllocatedTotal;
    public long bytesFreedTotal;
    public long gcCountRateHistogram;
    public long gcCountTotal;
    public long gcTimeTotal;
    public long recordTimestamp;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GcUsage{gcCountTotal=");
        sb.append(this.gcCountTotal);
        sb.append(", gcTimeTotal=");
        sb.append(this.gcTimeTotal);
        sb.append(", bytesAllocatedTotal=");
        sb.append(this.bytesAllocatedTotal);
        sb.append(", bytesFreedTotal=");
        sb.append(this.bytesFreedTotal);
        sb.append(", blockingGcCountTotal=");
        sb.append(this.blockingGcCountTotal);
        sb.append(", blockingGcTimeTotal=");
        sb.append(this.blockingGcTimeTotal);
        sb.append(", gcCountRateHistogram=");
        sb.append(this.gcCountRateHistogram);
        sb.append(", blockingGcCountRateHistogram=");
        sb.append(this.blockingGcCountRateHistogram);
        sb.append(", recordTimestamp=");
        sb.append(this.recordTimestamp);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
