package com.tt.miniapp.component.nativeview.camera.qrcode;

/* loaded from: classes30.dex */
public class DetectorResult {
    public final BitMatrix bits;
    public final ResultPoint[] points;

    public final BitMatrix getBits() {
        return this.bits;
    }

    public final ResultPoint[] getPoints() {
        return this.points;
    }

    public DetectorResult(BitMatrix bitMatrix, ResultPoint[] resultPointArr) {
        this.bits = bitMatrix;
        this.points = resultPointArr;
    }
}
