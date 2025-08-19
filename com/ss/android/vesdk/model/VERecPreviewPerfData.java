package com.ss.android.vesdk.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public class VERecPreviewPerfData {
    public float avgCostOfCamPreviewFirstNFrameInMS = -1.0f;
    public float avgCostOfPreviewFirstNFrameInMS = -1.0f;
    public float previewAvgRenderFps;
    public int previewLagCount;
    public int previewLagTotalDuration;
    public float previewRenderFps;
    public int previewSeriousLagCount;
    public int previewSubLagCount;
    public float previewSubRenderFps;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VERecPreviewPerfData{previewLagCount=");
        sb.append(this.previewLagCount);
        sb.append(", previewSeriousLagCount=");
        sb.append(this.previewSeriousLagCount);
        sb.append(", previewSubLagCount=");
        sb.append(this.previewSubLagCount);
        sb.append(", previewLagTotalDuration=");
        sb.append(this.previewLagTotalDuration);
        sb.append(", previewRenderFps=");
        sb.append(this.previewRenderFps);
        sb.append(", previewAvgRenderFps=");
        sb.append(this.previewAvgRenderFps);
        sb.append(", previewSubRenderFps=");
        sb.append(this.previewSubRenderFps);
        sb.append(", avgCostOfCamPreviewFirstNFrameInMS=");
        sb.append(this.avgCostOfCamPreviewFirstNFrameInMS);
        sb.append(", avgCostOfPreviewFirstNFrameInMS=");
        sb.append(this.avgCostOfPreviewFirstNFrameInMS);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
