package com.ss.android.vesdk;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public class VECameraFrameTime {
    public float avgCameraToEffectStart;
    public float avgEffectEndToDraw;
    public float avgEffectStartToEffectEnd;
    public float avgWait;
    public long frameCount;
    public float frameRenderCost;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VECameraFrameTime{avgCameraToEffectStart=");
        sb.append(this.avgCameraToEffectStart);
        sb.append(", avgEffectStartToEffectEnd=");
        sb.append(this.avgEffectStartToEffectEnd);
        sb.append(", avgEffectEndToDraw=");
        sb.append(this.avgEffectEndToDraw);
        sb.append(", avgWait=");
        sb.append(this.avgWait);
        sb.append(", frameCount=");
        sb.append(this.frameCount);
        sb.append(", frameRenderCost=");
        sb.append(this.frameRenderCost);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
