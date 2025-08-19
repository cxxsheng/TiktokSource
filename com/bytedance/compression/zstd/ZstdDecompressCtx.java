package com.bytedance.compression.zstd;

import X.AbstractC2321881Fnr;
import X.C1ISS;
import java.util.Arrays;

/* loaded from: classes49.dex */
public class ZstdDecompressCtx extends AbstractC2321881Fnr {
    public ZstdDictDecompress decompression_dict;
    public long nativePtr;

    private native long decompressByteArray0(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4);

    private native void free();

    private native void init();

    private native long loadDDict0(byte[] bArr);

    private native long loadDDictFast0(ZstdDictDecompress zstdDictDecompress);

    private native long reset0();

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

    public ZstdDecompressCtx() {
        init();
        if (0 != this.nativePtr) {
            storeFence();
            return;
        }
        throw new IllegalStateException("ZSTD_createDeCompressCtx failed");
    }

    private void ensureOpen() {
        if (this.nativePtr != 0) {
        } else {
            throw new IllegalStateException("Decompression context is closed");
        }
    }

    public void reset() {
        ensureOpen();
        long jReset0 = reset0();
        if (!Zstd.isError(jReset0)) {
        } else {
            throw new ZstdException(jReset0);
        }
    }

    public ZstdDecompressCtx loadDict(byte[] bArr) {
        if (this.nativePtr != 0) {
            acquireSharedLock();
            try {
                long jLoadDDict0 = loadDDict0(bArr);
                if (!Zstd.isError(jLoadDDict0)) {
                    this.decompression_dict = null;
                    return this;
                }
                throw new ZstdException(jLoadDDict0);
            } finally {
                releaseSharedLock();
            }
        }
        throw new IllegalStateException("Compression context is closed");
    }

    public ZstdDecompressCtx loadDict(ZstdDictDecompress zstdDictDecompress) {
        if (this.nativePtr != 0) {
            acquireSharedLock();
            zstdDictDecompress.acquireSharedLock();
            try {
                long jLoadDDictFast0 = loadDDictFast0(zstdDictDecompress);
                if (!Zstd.isError(jLoadDDictFast0)) {
                    this.decompression_dict = zstdDictDecompress;
                    return this;
                }
                throw new ZstdException(jLoadDDictFast0);
            } finally {
                zstdDictDecompress.releaseSharedLock();
                releaseSharedLock();
            }
        }
        throw new IllegalStateException("Decompression context is closed");
    }

    public byte[] decompress(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        int iDecompress = decompress(bArr2, bArr);
        if (iDecompress != i) {
            return Arrays.copyOfRange(bArr2, 0, iDecompress);
        }
        return bArr2;
    }

    public int decompress(byte[] bArr, byte[] bArr2) {
        return decompressByteArray(bArr, 0, bArr.length, bArr2, 0, bArr2.length);
    }

    public int decompressByteArray(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        if (this.nativePtr != 0) {
            acquireSharedLock();
            try {
                long jDecompressByteArray0 = decompressByteArray0(bArr, i, i2, bArr2, i3, i4);
                if (!Zstd.isError(jDecompressByteArray0)) {
                    if (jDecompressByteArray0 <= 2147483647L) {
                        return (int) jDecompressByteArray0;
                    }
                    throw new ZstdException(Zstd.errGeneric(), "Output size is greater than MAX_INT");
                }
                throw new ZstdException(jDecompressByteArray0);
            } finally {
                releaseSharedLock();
            }
        }
        throw new IllegalStateException("Decompression context is closed");
    }
}
