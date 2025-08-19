package com.bytedance.gkfs.io;

/* loaded from: classes41.dex */
public enum ChunkFrom {
    Parallel("parallel_cache"),
    Disk("disk"),
    Global("global_cache");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    ChunkFrom(String str) {
        this.value = str;
    }
}
