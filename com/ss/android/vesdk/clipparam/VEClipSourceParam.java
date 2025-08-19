package com.ss.android.vesdk.clipparam;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public class VEClipSourceParam {
    public int clipColorValue;
    public int clipHeight;
    public int clipRefIndex;
    public int clipWidth;
    public int sourceType;
    public String clipFilePath = "";
    public String clipSegmentId = "";

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEClipSourceParam{sourceType=");
        sb.append(this.sourceType);
        sb.append(", clipFilePath='");
        sb.append(this.clipFilePath);
        sb.append('\'');
        sb.append(", clipSegmentId='");
        sb.append(this.clipSegmentId);
        sb.append('\'');
        sb.append(", clipRefIndex=");
        sb.append(this.clipRefIndex);
        sb.append(", clipColorValue=");
        sb.append(this.clipColorValue);
        sb.append(", clipWidth=");
        sb.append(this.clipWidth);
        sb.append(", clipHeight=");
        sb.append(this.clipHeight);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
