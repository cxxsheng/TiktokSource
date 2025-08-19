package com.bytedance.android.livesdkapi.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes16.dex */
public final class P2PSuggestInfo {
    public int LIZ = -1;
    public final int LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("P2PSuggestInfo(triggerType=");
        sb.append(this.LIZ);
        sb.append(", suggestStatus=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public P2PSuggestInfo(int i) {
        this.LIZIZ = i;
    }
}
