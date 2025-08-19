package com.tt.miniapp.component.nativeview.camera.qrcode.decoder;

import com.tt.miniapp.component.nativeview.camera.qrcode.ResultPoint;

/* loaded from: classes30.dex */
public final class QRCodeDecoderMetaData {
    public final boolean mirrored;

    public boolean isMirrored() {
        return this.mirrored;
    }

    public QRCodeDecoderMetaData(boolean z) {
        this.mirrored = z;
    }

    public void applyMirroredCorrection(ResultPoint[] resultPointArr) {
        if (this.mirrored && resultPointArr != null && resultPointArr.length >= 3) {
            ResultPoint resultPoint = resultPointArr[0];
            resultPointArr[0] = resultPointArr[2];
            resultPointArr[2] = resultPoint;
        }
    }
}
