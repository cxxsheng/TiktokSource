package com.bytedance.nita.api;

/* loaded from: classes47.dex */
public enum TtlType {
    INFINITE(0),
    SHORT(15000),
    LONG(60000),
    ACTIVITY_DESTORY(-1);

    public final long delay;

    public final long getDelay() {
        return this.delay;
    }

    TtlType(long j) {
        this.delay = j;
    }
}
