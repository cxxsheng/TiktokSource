package com.bytedance.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes29.dex */
public class ReceiveMsgExtra {
    public int LIZ = -1;
    public long LIZIZ = -1;
    public int LIZJ = -1;
    public ReceiveMsgMetrics metrics;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{newBadgeCountInRecentLink:");
        sb.append(this.LIZ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }
}
