package com.google.zxing.qrcode.encoder;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.Version;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes30.dex */
public final class QRCode {
    public Mode LIZ;
    public ErrorCorrectionLevel LIZIZ;
    public int LIZJ = -1;
    public ByteMatrix matrix;
    public Version version;

    public ByteMatrix getMatrix() {
        return this.matrix;
    }

    public Version getVersion() {
        return this.version;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(CameraPositionSearchWaitTime.DEFAULT);
        sb.append("<<\n mode: ");
        sb.append(this.LIZ);
        sb.append("\n ecLevel: ");
        sb.append(this.LIZIZ);
        sb.append("\n version: ");
        sb.append(this.version);
        sb.append("\n maskPattern: ");
        sb.append(this.LIZJ);
        if (this.matrix == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.matrix);
        }
        sb.append(">>\n");
        return sb.toString();
    }

    public final void LIZ(ByteMatrix byteMatrix) {
        this.matrix = byteMatrix;
    }

    public final void LIZIZ(Version version) {
        this.version = version;
    }
}
