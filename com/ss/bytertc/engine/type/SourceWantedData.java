package com.ss.bytertc.engine.type;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.InternalSourceWantedData;

/* loaded from: classes8.dex */
public class SourceWantedData {
    public int frameRate;
    public int height;
    public int width;

    public SourceWantedData() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SourceWantedData{width='");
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

    public SourceWantedData(InternalSourceWantedData internalSourceWantedData) {
        this.width = internalSourceWantedData.width;
        this.height = internalSourceWantedData.height;
        this.frameRate = internalSourceWantedData.frameRate;
    }
}
