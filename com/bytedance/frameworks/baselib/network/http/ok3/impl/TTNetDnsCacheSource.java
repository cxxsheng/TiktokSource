package com.bytedance.frameworks.baselib.network.http.ok3.impl;

/* loaded from: classes13.dex */
public enum TTNetDnsCacheSource {
    UNKNOWN(-1),
    SOURCE_HTTPDNS(3),
    SOURCE_PROC(6),
    SOURCE_PRELOAD_BATCH_HTTPDNS(7),
    SOURCE_ASYNC_BATCH_HTTPDNS(8);

    public final int mValue;

    TTNetDnsCacheSource(int i) {
        this.mValue = i;
    }
}
