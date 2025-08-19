package com.bytedance.ies.ugc.aweme.cube.api.model;

/* loaded from: classes26.dex */
public class DecodeRecord {
    public final boolean codeCached;
    public final long version;

    public final boolean getCodeCached() {
        return this.codeCached;
    }

    public final long getVersion() {
        return this.version;
    }

    public DecodeRecord(long j, boolean z) {
        this.version = j;
        this.codeCached = z;
    }
}
