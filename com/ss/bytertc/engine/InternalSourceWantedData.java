package com.ss.bytertc.engine;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class InternalSourceWantedData {
    public int frameRate;
    public int height;
    public int width;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InternalSourceWantedData{width='");
        sb.append(this.width);
        sb.append('\'');
        sb.append(", height='");
        sb.append(this.height);
        sb.append('\'');
        sb.append(", frameRate='");
        sb.append(this.frameRate);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static InternalSourceWantedData create(int i, int i2, int i3) {
        return new InternalSourceWantedData(i, i2, i3);
    }

    public InternalSourceWantedData(int i, int i2, int i3) {
        this.width = i;
        this.height = i2;
        this.frameRate = i3;
    }
}
