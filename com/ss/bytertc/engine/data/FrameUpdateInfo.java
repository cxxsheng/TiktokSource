package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes53.dex */
public class FrameUpdateInfo {
    public int frameRate;
    public int pixel;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrameUpdateInfo{pixel='");
        sb.append(this.pixel);
        sb.append('\'');
        sb.append(", frameRate='");
        sb.append(this.frameRate);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public FrameUpdateInfo(int i, int i2) {
        this.pixel = i;
        this.frameRate = i2;
    }
}
