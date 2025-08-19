package com.lynx.serval.svg.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public class StopModel {
    public long mColor;
    public float mOffset;
    public float mStopOpacity;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StopModel{mOffset=");
        sb.append(this.mOffset);
        sb.append(", mColor=");
        sb.append(this.mColor);
        sb.append(", mStopOpacity=");
        sb.append(this.mStopOpacity);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public StopModel(float f, long j, float f2) {
        this.mOffset = f;
        this.mColor = j;
        this.mStopOpacity = f2;
    }
}
