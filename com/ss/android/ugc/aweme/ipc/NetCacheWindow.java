package com.ss.android.ugc.aweme.ipc;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes44.dex */
public class NetCacheWindow {
    public boolean cacheAvailable;
    public int mode;
    public int priority;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetCacheWindow{mode='");
        sb.append(this.mode);
        sb.append('\'');
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(", cacheAvailable=");
        sb.append(this.cacheAvailable);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public NetCacheWindow(int i, int i2, boolean z) {
        this.mode = i;
        this.priority = i2;
        this.cacheAvailable = z;
    }
}
