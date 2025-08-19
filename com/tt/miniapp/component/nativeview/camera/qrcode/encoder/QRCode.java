package com.tt.miniapp.component.nativeview.camera.qrcode.encoder;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.tt.miniapp.component.nativeview.camera.qrcode.decoder.ErrorCorrectionLevel;
import com.tt.miniapp.component.nativeview.camera.qrcode.decoder.Mode;
import com.tt.miniapp.component.nativeview.camera.qrcode.decoder.Version;

/* loaded from: classes30.dex */
public final class QRCode {
    public ErrorCorrectionLevel ecLevel;
    public int maskPattern = -1;
    public ByteMatrix matrix;
    public Mode mode;
    public Version version;

    public static boolean isValidMaskPattern(int i) {
        return i >= 0 && i < 8;
    }

    public ErrorCorrectionLevel getECLevel() {
        return this.ecLevel;
    }

    public int getMaskPattern() {
        return this.maskPattern;
    }

    public ByteMatrix getMatrix() {
        return this.matrix;
    }

    public Mode getMode() {
        return this.mode;
    }

    public Version getVersion() {
        return this.version;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(CameraPositionSearchWaitTime.DEFAULT);
        sb.append("<<\n mode: ");
        sb.append(this.mode);
        sb.append("\n ecLevel: ");
        sb.append(this.ecLevel);
        sb.append("\n version: ");
        sb.append(this.version);
        sb.append("\n maskPattern: ");
        sb.append(this.maskPattern);
        if (this.matrix == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.matrix);
        }
        sb.append(">>\n");
        return sb.toString();
    }

    public void setECLevel(ErrorCorrectionLevel errorCorrectionLevel) {
        this.ecLevel = errorCorrectionLevel;
    }

    public void setMaskPattern(int i) {
        this.maskPattern = i;
    }

    public void setMatrix(ByteMatrix byteMatrix) {
        this.matrix = byteMatrix;
    }

    public void setMode(Mode mode) {
        this.mode = mode;
    }

    public void setVersion(Version version) {
        this.version = version;
    }
}
