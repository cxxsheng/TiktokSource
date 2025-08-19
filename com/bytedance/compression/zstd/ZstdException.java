package com.bytedance.compression.zstd;

/* loaded from: classes49.dex */
public class ZstdException extends RuntimeException {
    public long code;

    public long getErrorCode() {
        return this.code;
    }

    public ZstdException(long j) {
        this(Zstd.getErrorCode(j), Zstd.getErrorName(j));
    }

    public ZstdException(long j, String str) {
        super(str);
        this.code = j;
    }
}
