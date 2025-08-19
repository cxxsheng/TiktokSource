package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class VideoRateInfo {
    public int bitrateKbps;
    public int fps;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoRateInfo{fps='");
        sb.append(this.fps);
        sb.append('\'');
        sb.append(", bitrateKbps='");
        sb.append(this.bitrateKbps);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VideoRateInfo(int i, int i2) {
        this.fps = i;
        this.bitrateKbps = i2;
    }
}
