package com.dragon.reader.lib.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public final class TurnPageByUserArgs {
    public final TYPE LIZ;

    /* loaded from: classes43.dex */
    public enum TYPE {
        CLICK_NEXT,
        CLICK_PRE,
        SMOOTH_NEXT,
        SMOOTH_PRE,
        REDIRECT
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TurnPageByUserArgs{type=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public TurnPageByUserArgs(TYPE type) {
        this.LIZ = type;
    }
}
