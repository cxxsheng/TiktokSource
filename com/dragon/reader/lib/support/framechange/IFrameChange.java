package com.dragon.reader.lib.support.framechange;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class IFrameChange {
    public final boolean LIZ;
    public boolean LIZIZ;
    public String reason = "";

    public final String getReason() {
        return this.reason;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append('@');
        sb.append(Integer.toHexString(hashCode()));
        return StringBuilderCache.release(sb);
    }

    public IFrameChange(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
