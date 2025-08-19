package com.ss.bytertc.engine;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class SubscribeVideoConfig {
    public int priority;
    public int videoIndex;

    public int getPriority() {
        return this.priority;
    }

    public int getVideoIndex() {
        return this.videoIndex;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribeVideoConfig{videoIndex=");
        sb.append(this.videoIndex);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public SubscribeVideoConfig(int i, int i2) {
        this.videoIndex = i;
        this.priority = i2;
    }
}
