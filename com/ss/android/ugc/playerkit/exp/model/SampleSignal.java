package com.ss.android.ugc.playerkit.exp.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public final class SampleSignal {
    public final boolean observeMode;
    public final int updateInterval = 10000;

    public final boolean getObserveMode() {
        return this.observeMode;
    }

    public final int getUpdateInterval() {
        return this.updateInterval;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateInterval-");
        sb.append(this.updateInterval);
        sb.append(", observerMode-");
        sb.append(this.observeMode);
        return StringBuilderCache.release(sb);
    }
}
