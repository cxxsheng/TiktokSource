package com.google.zxing;

import com.google.zxing.common.BitMatrix;

/* loaded from: classes30.dex */
public final class BinaryBitmap {
    public final Binarizer LIZ;
    public BitMatrix LIZIZ;

    public final BitMatrix LIZ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = this.LIZ.LIZ();
        }
        return this.LIZIZ;
    }

    public final String toString() {
        try {
            return LIZ().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }

    public BinaryBitmap(Binarizer binarizer) {
        if (binarizer != null) {
            this.LIZ = binarizer;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }
}
