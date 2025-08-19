package com.tt.miniapp.component.nativeview.camera.qrcode.decoder;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.camera.qrcode.BitMatrix;
import com.tt.miniapp.component.nativeview.camera.qrcode.ChecksumException;
import com.tt.miniapp.component.nativeview.camera.qrcode.DecodeHintType;
import com.tt.miniapp.component.nativeview.camera.qrcode.DecoderResult;
import com.tt.miniapp.component.nativeview.camera.qrcode.FormatException;
import com.tt.miniapp.component.nativeview.camera.qrcode.reedsolomon.GenericGF;
import com.tt.miniapp.component.nativeview.camera.qrcode.reedsolomon.ReedSolomonDecoder;
import com.tt.miniapp.component.nativeview.camera.qrcode.reedsolomon.ReedSolomonException;
import java.util.Map;

/* loaded from: classes30.dex */
public final class Decoder {
    public final ReedSolomonDecoder rsDecoder = new ReedSolomonDecoder(GenericGF.QR_CODE_FIELD_256);

    public DecoderResult decode(boolean[][] zArr) {
        return decode(zArr, (Map<DecodeHintType, ?>) null);
    }

    public DecoderResult decode(BitMatrix bitMatrix) {
        return decode(bitMatrix, (Map<DecodeHintType, ?>) null);
    }

    public DecoderResult decode(boolean[][] zArr, Map<DecodeHintType, ?> map) {
        return decode(BitMatrix.parse(zArr), map);
    }

    private void correctErrors(byte[] bArr, int i) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.rsDecoder.decode(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (ReedSolomonException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.qr.dec.dec3", "cor2err3", "com/tt/miniapp/component/nativeview/camera/qrcode/reedsolomon/ReedSolomonException", ProfileManager.VERSION);
            throw ChecksumException.getChecksumInstance();
        }
    }

    public DecoderResult decode(BitMatrix bitMatrix, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        ChecksumException e;
        BitMatrixParser bitMatrixParser = new BitMatrixParser(bitMatrix);
        FormatException formatException = null;
        try {
            return decode(bitMatrixParser, map);
        } catch (ChecksumException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.qr.dec.dec3", "dec", "com/tt/miniapp/component/nativeview/camera/qrcode/ChecksumException", ProfileManager.VERSION);
            try {
                bitMatrixParser.remask();
                bitMatrixParser.setMirror(true);
                bitMatrixParser.readVersion();
                bitMatrixParser.readFormatInformation();
                bitMatrixParser.mirror();
                DecoderResult decoderResultDecode = decode(bitMatrixParser, map);
                decoderResultDecode.setOther(new QRCodeDecoderMetaData(true));
                return decoderResultDecode;
            } catch (ChecksumException | FormatException e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.com3.na.cam1.qr.dec.dec3", "dec", "com/tt/miniapp/component/nativeview/camera/qrcode/FormatException", ProfileManager.VERSION);
                if (formatException != null) {
                    throw formatException;
                }
                throw e;
            }
        } catch (FormatException e4) {
            CatcherTrace.reportThrowable(e4, "c.tt.m.com3.na.cam1.qr.dec.dec3", "dec", "com/tt/miniapp/component/nativeview/camera/qrcode/FormatException", ProfileManager.VERSION);
            e = null;
            formatException = e4;
            bitMatrixParser.remask();
            bitMatrixParser.setMirror(true);
            bitMatrixParser.readVersion();
            bitMatrixParser.readFormatInformation();
            bitMatrixParser.mirror();
            DecoderResult decoderResultDecode2 = decode(bitMatrixParser, map);
            decoderResultDecode2.setOther(new QRCodeDecoderMetaData(true));
            return decoderResultDecode2;
        }
    }

    private DecoderResult decode(BitMatrixParser bitMatrixParser, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        Version version = bitMatrixParser.readVersion();
        ErrorCorrectionLevel errorCorrectionLevel = bitMatrixParser.readFormatInformation().getErrorCorrectionLevel();
        DataBlock[] dataBlocks = DataBlock.getDataBlocks(bitMatrixParser.readCodewords(), version, errorCorrectionLevel);
        int numDataCodewords = 0;
        for (DataBlock dataBlock : dataBlocks) {
            numDataCodewords += dataBlock.getNumDataCodewords();
        }
        byte[] bArr = new byte[numDataCodewords];
        int i = 0;
        for (DataBlock dataBlock2 : dataBlocks) {
            byte[] codewords = dataBlock2.getCodewords();
            int numDataCodewords2 = dataBlock2.getNumDataCodewords();
            correctErrors(codewords, numDataCodewords2);
            int i2 = 0;
            while (i2 < numDataCodewords2) {
                bArr[i] = codewords[i2];
                i2++;
                i++;
            }
        }
        return DecodedBitStreamParser.decode(bArr, version, errorCorrectionLevel, map);
    }
}
