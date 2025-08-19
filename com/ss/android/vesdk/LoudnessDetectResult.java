package com.ss.android.vesdk;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public class LoudnessDetectResult {
    public double avgLoudness;
    public double peakLoudness;
    public int result;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoudnessDetectResult{result=");
        sb.append(this.result);
        sb.append(", avgLoudness=");
        sb.append(this.avgLoudness);
        sb.append(", peakLoudness=");
        sb.append(this.peakLoudness);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
