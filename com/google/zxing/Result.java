package com.google.zxing;

import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes30.dex */
public final class Result {
    public final String LIZ;
    public final byte[] LIZIZ;
    public ResultPoint[] LIZJ;
    public final BarcodeFormat LIZLLL;
    public Map<ResultMetadataType, Object> LJ;
    public final long LJFF;

    public BarcodeFormat getBarcodeFormat() {
        return this.LIZLLL;
    }

    public byte[] getRawBytes() {
        return this.LIZIZ;
    }

    public Map<ResultMetadataType, Object> getResultMetadata() {
        return this.LJ;
    }

    public ResultPoint[] getResultPoints() {
        return this.LIZJ;
    }

    public String getText() {
        return this.LIZ;
    }

    public long getTimestamp() {
        return this.LJFF;
    }

    public final String toString() {
        return this.LIZ;
    }

    public final void LIZ(Map<ResultMetadataType, Object> map) {
        if (map != null) {
            Map<ResultMetadataType, Object> map2 = this.LJ;
            if (map2 == null) {
                this.LJ = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public final void LIZIZ(ResultMetadataType resultMetadataType, Object obj) {
        if (this.LJ == null) {
            this.LJ = new EnumMap(ResultMetadataType.class);
        }
        this.LJ.put(resultMetadataType, obj);
    }

    public Result(String str, byte[] bArr, ResultPoint[] resultPointArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, resultPointArr, barcodeFormat, System.currentTimeMillis());
    }

    public Result(String str, byte[] bArr, ResultPoint[] resultPointArr, BarcodeFormat barcodeFormat, long j) {
        this.LIZ = str;
        this.LIZIZ = bArr;
        this.LIZJ = resultPointArr;
        this.LIZLLL = barcodeFormat;
        this.LJFF = j;
    }
}
