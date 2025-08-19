package com.google.zxing;

import java.util.Map;

/* loaded from: classes30.dex */
public final class MultiFormatReader implements Reader {
    public static final Reader[] LIZJ = new Reader[0];
    public Map<DecodeHintType, ?> LIZ;
    public Reader[] LIZIZ;

    @Override // com.google.zxing.Reader
    public void reset() {
        Reader[] readerArr = this.LIZIZ;
        if (readerArr != null) {
            for (Reader reader : readerArr) {
                reader.reset();
            }
        }
    }

    @Override // com.google.zxing.Reader
    public final Result decode(BinaryBitmap binaryBitmap) {
        setHints(null);
        return LIZ(binaryBitmap);
    }

    public Result decodeWithState(BinaryBitmap binaryBitmap) {
        if (this.LIZIZ == null) {
            setHints(null);
        }
        return LIZ(binaryBitmap);
    }

    public final Result LIZ(BinaryBitmap binaryBitmap) throws NotFoundException {
        Reader[] readerArr = this.LIZIZ;
        if (readerArr != null) {
            for (Reader reader : readerArr) {
                try {
                    return reader.decode(binaryBitmap, this.LIZ);
                } catch (ReaderException unused) {
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setHints(final java.util.Map<com.google.zxing.DecodeHintType, ?> r6) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.MultiFormatReader.setHints(java.util.Map):void");
    }

    @Override // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap, Map<DecodeHintType, ?> map) {
        setHints(map);
        return LIZ(binaryBitmap);
    }
}
