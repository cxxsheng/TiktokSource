package com.ss.android.vesdk.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class VERecPerformanceData {
    public float avgCostOfRecFirstNFrameInMS = -1.0f;
    public int countOfLastFragFrames;
    public float recordAvgRenderFps;
    public int recordLagCount;
    public int recordLagTotalDuration;
    public float recordRenderFps;
    public int recordSeriousLagCount;
    public float recordWriteFps;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VERecPerformanceData{recordLagCount=");
        sb.append(this.recordLagCount);
        sb.append(", recordSeriousLagCount=");
        sb.append(this.recordSeriousLagCount);
        sb.append(", recordLagTotalDuration=");
        sb.append(this.recordLagTotalDuration);
        sb.append(", countOfLastFragFrames=");
        sb.append(this.countOfLastFragFrames);
        sb.append(", avgCostOfRecFirstNFrameInMS=");
        sb.append(this.avgCostOfRecFirstNFrameInMS);
        sb.append(", recordRenderFps=");
        sb.append(this.recordRenderFps);
        sb.append(", recordWriteFps=");
        sb.append(this.recordWriteFps);
        sb.append(", recordAvgRenderFps=");
        sb.append(this.recordAvgRenderFps);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
