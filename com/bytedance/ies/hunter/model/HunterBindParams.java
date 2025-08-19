package com.bytedance.ies.hunter.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes47.dex */
public final class HunterBindParams {
    public boolean LIZ = true;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFirstBind: ");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }
}
