package com.bytedance.compression.zstd;

import X.C1ISS;
import X.C1IST;

/* loaded from: classes49.dex */
public class ZstdDictCompress extends C1IST {
    public int level;
    public long nativePtr;

    private native void free();

    private native void init(byte[] bArr, int i, int i2, int i3);

    static {
        C1ISS.LIZ();
    }

    @Override // X.AbstractC2321881Fnr, java.io.Closeable, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() {
        super.close();
    }

    public int level() {
        return this.level;
    }

    @Override // X.AbstractC2321881Fnr
    public void doClose() {
        if (this.nativePtr != 0) {
            free();
            this.nativePtr = 0L;
        }
    }

    public ZstdDictCompress(byte[] bArr, int i) {
        this(bArr, 0, bArr.length, i);
    }

    public ZstdDictCompress(byte[] bArr, int i, int i2, int i3) {
        ZstdCompress.defaultCompressionLevel();
        this.level = i3;
        if (bArr.length - i >= 0) {
            init(bArr, i, i2, i3);
            if (0 != this.nativePtr) {
                storeFence();
                return;
            }
            throw new IllegalStateException("ZSTD_createCDict failed");
        }
        throw new IllegalArgumentException("Dictionary buffer is to short");
    }
}
