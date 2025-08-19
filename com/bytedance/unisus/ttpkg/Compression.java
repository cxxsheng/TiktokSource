package com.bytedance.unisus.ttpkg;

/* loaded from: classes4.dex */
public enum Compression {
    None("none"),
    Brotli("br"),
    Gzip("gzip"),
    Zstd("zstd");

    public final String id;

    public final String getId() {
        return this.id;
    }

    Compression(String str) {
        this.id = str;
    }
}
