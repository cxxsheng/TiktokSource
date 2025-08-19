package com.bytedance.android.livesdkapi.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes16.dex */
public final class SharpenParams {
    public final Integer LIZ;
    public final int LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharpenParams(legacyOption=");
        sb.append(this.LIZ);
        sb.append(", level=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public SharpenParams(Integer num, int i) {
        this.LIZ = num;
        this.LIZIZ = i;
    }
}
