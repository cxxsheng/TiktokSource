package com.ss.android.ttve.vealgorithm.params;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public class VEBorderDetectResult extends VEAlgorithmResult {
    public int frameHeight;
    public int frameWidth;
    public int x1;
    public int x2;
    public int y1;
    public int y2;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBorderDetectResult{x1=");
        sb.append(this.x1);
        sb.append(", y1=");
        sb.append(this.y1);
        sb.append(", x2=");
        sb.append(this.x2);
        sb.append(", y2=");
        sb.append(this.y2);
        sb.append(", frameWidth=");
        sb.append(this.frameWidth);
        sb.append(", frameHeight=");
        sb.append(this.frameHeight);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEBorderDetectResult(int i, int i2, int i3, int i4, int i5, int i6) {
        this.type = VEAlgorithmType.VE_ALGORITHM_TYPE_BORDER_DETECT;
        this.x1 = i;
        this.y1 = i2;
        this.x2 = i3;
        this.y2 = i4;
        this.frameWidth = i5;
        this.frameHeight = i6;
    }
}
