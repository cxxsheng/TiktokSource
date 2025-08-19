package com.tt.miniapp.component.nativeview.camera.qrcode;

/* loaded from: classes30.dex */
public abstract class Binarizer {
    public final LuminanceSource source;

    public abstract Binarizer createBinarizer(LuminanceSource luminanceSource);

    public abstract BitMatrix getBlackMatrix();

    public abstract BitArray getBlackRow(int i, BitArray bitArray);

    public final LuminanceSource getLuminanceSource() {
        return this.source;
    }

    public final int getHeight() {
        return this.source.getHeight();
    }

    public final int getWidth() {
        return this.source.getWidth();
    }

    public Binarizer(LuminanceSource luminanceSource) {
        this.source = luminanceSource;
    }
}
