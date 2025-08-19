package com.bytedance.locallife.live.goodsshelves.manager;

/* loaded from: classes13.dex */
public enum RetryMode {
    NORMAL(2),
    FUSE(0);

    public final long times;

    public final long getTimes() {
        return this.times;
    }

    RetryMode(long j) {
        this.times = j;
    }
}
