package com.ttnet.org.chromium.net.impl;

/* loaded from: classes41.dex */
public class TTCompressManager {
    public static native byte[] nativeCompressData(byte[] bArr, int i, int i2, int i3);

    public static native byte[] nativeDecompressData(byte[] bArr, int i, int i2);

    public enum CompressType {
        GZIP(1),
        BROTLI(2),
        ZSTD(3);

        public final int mType;

        public int getValue() {
            return this.mType;
        }

        CompressType(int i) {
            this.mType = i;
        }
    }

    public static byte[] decompressData(byte[] bArr, int i, CompressType compressType) {
        return nativeDecompressData(bArr, i, compressType.getValue());
    }

    public static byte[] compressData(byte[] bArr, int i, int i2, CompressType compressType) {
        return nativeCompressData(bArr, i, i2, compressType.getValue());
    }
}
