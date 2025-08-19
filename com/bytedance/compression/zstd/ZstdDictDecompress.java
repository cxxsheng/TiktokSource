package com.bytedance.compression.zstd;

import X.C1ISS;
import X.C1IST;

/* loaded from: classes49.dex */
public class ZstdDictDecompress extends C1IST {
    public long nativePtr;

    private native void free();

    private native void init(byte[] bArr, int i, int i2);

    static {
        C1ISS.LIZ();
    }

    @Override // X.AbstractC2321881Fnr, java.io.Closeable, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() {
        super.close();
    }

    @Override // X.AbstractC2321881Fnr
    public void doClose() {
        if (this.nativePtr != 0) {
            free();
            this.nativePtr = 0L;
        }
    }

    public ZstdDictDecompress(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public ZstdDictDecompress(byte[] bArr, int i, int i2) {
        init(bArr, i, i2);
        if (this.nativePtr != 0) {
            storeFence();
            return;
        }
        throw new IllegalStateException("ZSTD_createDDict failed");
    }
}
