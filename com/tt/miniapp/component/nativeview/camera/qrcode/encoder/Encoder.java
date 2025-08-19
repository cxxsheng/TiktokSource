package com.tt.miniapp.component.nativeview.camera.qrcode.encoder;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.tt.miniapp.component.nativeview.camera.qrcode.BitArray;
import com.tt.miniapp.component.nativeview.camera.qrcode.CharacterSetECI;
import com.tt.miniapp.component.nativeview.camera.qrcode.WriterException;
import com.tt.miniapp.component.nativeview.camera.qrcode.decoder.ErrorCorrectionLevel;
import com.tt.miniapp.component.nativeview.camera.qrcode.decoder.Mode;
import com.tt.miniapp.component.nativeview.camera.qrcode.decoder.Version;
import com.tt.miniapp.component.nativeview.camera.qrcode.reedsolomon.GenericGF;
import com.tt.miniapp.component.nativeview.camera.qrcode.reedsolomon.ReedSolomonEncoder;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes30.dex */
public final class Encoder {
    public static final int[] ALPHANUMERIC_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* renamed from: com.tt.miniapp.component.nativeview.camera.qrcode.encoder.Encoder$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode;

        static {
            int[] iArr = new int[Mode.values().length];
            $SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode = iArr;
            try {
                iArr[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.qr.enc1.Encoder$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.com3.na.cam1.qr.enc1.Encoder$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.com3.na.cam1.qr.enc1.Encoder$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.com3.na.cam1.qr.enc1.Encoder$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static Mode chooseMode(String str) {
        return chooseMode(str, null);
    }

    public static int getAlphanumericCode(int i) {
        int[] iArr = ALPHANUMERIC_TABLE;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    public static int calculateMaskPenalty(ByteMatrix byteMatrix) {
        return MaskUtil.applyMaskPenaltyRule1(byteMatrix) + MaskUtil.applyMaskPenaltyRule2(byteMatrix) + MaskUtil.applyMaskPenaltyRule3(byteMatrix) + MaskUtil.applyMaskPenaltyRule4(byteMatrix);
    }

    public static boolean isOnlyDoubleByteKanji(String str) throws UnsupportedEncodingException {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i = 0; i < length; i += 2) {
                int i2 = bytes[i] & 255;
                if (i2 < 129 || (i2 > 159 && (i2 < 224 || i2 > 235))) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.qr.enc1.Encoder", "isOnlyDoubleByteKanji", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            return false;
        }
    }

    public static QRCode encode(String str, ErrorCorrectionLevel errorCorrectionLevel) {
        return encode(str, errorCorrectionLevel, null);
    }

    public static void appendModeInfo(Mode mode, BitArray bitArray) {
        bitArray.appendBits(mode.getBits(), 4);
    }

    public static void appendECI(CharacterSetECI characterSetECI, BitArray bitArray) {
        bitArray.appendBits(Mode.ECI.getBits(), 4);
        bitArray.appendBits(characterSetECI.getValue(), 8);
    }

    public static Version chooseVersion(int i, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        int i2 = 1;
        do {
            Version versionForNumber = Version.getVersionForNumber(i2);
            if (willFit(i, versionForNumber, errorCorrectionLevel)) {
                return versionForNumber;
            }
            i2++;
        } while (i2 <= 40);
        throw new WriterException("Data too big");
    }

    public static void appendAlphanumericBytes(CharSequence charSequence, BitArray bitArray) throws WriterException {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int alphanumericCode = getAlphanumericCode(charSequence.charAt(i));
            if (alphanumericCode != -1) {
                int i2 = i + 1;
                if (i2 < length) {
                    int alphanumericCode2 = getAlphanumericCode(charSequence.charAt(i2));
                    if (alphanumericCode2 != -1) {
                        bitArray.appendBits((alphanumericCode * 45) + alphanumericCode2, 11);
                        i += 2;
                    } else {
                        throw new WriterException();
                    }
                } else {
                    bitArray.appendBits(alphanumericCode, 6);
                    i = i2;
                }
            } else {
                throw new WriterException();
            }
        }
    }

    public static byte[] generateECBytes(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new ReedSolomonEncoder(GenericGF.QR_CODE_FIELD_256).encode(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032 A[LOOP:0: B:4:0x0008->B:16:0x0032, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0041 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void appendKanjiBytes(java.lang.String r6, com.tt.miniapp.component.nativeview.camera.qrcode.BitArray r7) throws com.tt.miniapp.component.nativeview.camera.qrcode.WriterException, java.io.UnsupportedEncodingException {
        /*
            java.lang.String r0 = "Shift_JIS"
            byte[] r6 = r6.getBytes(r0)     // Catch: java.io.UnsupportedEncodingException -> L4a
            int r5 = r6.length
            r4 = 0
        L8:
            if (r4 >= r5) goto L49
            r0 = r6[r4]
            r1 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r4 + 1
            r0 = r6[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r3 = r1 << 8
            r3 = r3 | r0
            r2 = 33088(0x8140, float:4.6366E-41)
            r1 = -1
            if (r3 < r2) goto L41
            r0 = 40956(0x9ffc, float:5.7392E-41)
            if (r3 <= r0) goto L2f
            r0 = 57408(0xe040, float:8.0446E-41)
            if (r3 < r0) goto L41
            r0 = 60351(0xebbf, float:8.457E-41)
            if (r3 > r0) goto L41
            r2 = 49472(0xc140, float:6.9325E-41)
        L2f:
            int r3 = r3 - r2
            if (r3 == r1) goto L41
            int r0 = r3 >> 8
            int r1 = r0 * 192
            r0 = r3 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r0
            r0 = 13
            r7.appendBits(r1, r0)
            int r4 = r4 + 2
            goto L8
        L41:
            com.tt.miniapp.component.nativeview.camera.qrcode.WriterException r1 = new com.tt.miniapp.component.nativeview.camera.qrcode.WriterException
            java.lang.String r0 = "Invalid byte sequence"
            r1.<init>(r0)
            throw r1
        L49:
            return
        L4a:
            r4 = move-exception
            java.lang.String r3 = "java/io/UnsupportedEncodingException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.tt.m.com3.na.cam1.qr.enc1.Encoder"
            java.lang.String r0 = "appendKanjiBytes"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.tt.miniapp.component.nativeview.camera.qrcode.WriterException r0 = new com.tt.miniapp.component.nativeview.camera.qrcode.WriterException
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.camera.qrcode.encoder.Encoder.appendKanjiBytes(java.lang.String, com.tt.miniapp.component.nativeview.camera.qrcode.BitArray):void");
    }

    public static void appendNumericBytes(CharSequence charSequence, BitArray bitArray) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iCharAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                bitArray.appendBits((iCharAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    bitArray.appendBits((iCharAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    bitArray.appendBits(iCharAt, 4);
                }
            }
        }
    }

    public static Mode chooseMode(String str, String str2) {
        if ("Shift_JIS".equals(str2) && isOnlyDoubleByteKanji(str)) {
            return Mode.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z2 = true;
            } else if (getAlphanumericCode(cCharAt) != -1) {
                z = true;
            } else {
                return Mode.BYTE;
            }
        }
        if (z) {
            return Mode.ALPHANUMERIC;
        }
        if (z2) {
            return Mode.NUMERIC;
        }
        return Mode.BYTE;
    }

    public static void terminateBits(int i, BitArray bitArray) throws WriterException {
        int i2;
        int i3 = i * 8;
        if (bitArray.getSize() <= i3) {
            int i4 = 0;
            while (bitArray.getSize() < i3) {
                bitArray.appendBit(false);
                i4++;
                if (i4 >= 4) {
                    break;
                }
            }
            int size = bitArray.getSize() & 7;
            if (size > 0) {
                while (size < 8) {
                    bitArray.appendBit(false);
                    size++;
                }
            }
            int sizeInBytes = i - bitArray.getSizeInBytes();
            for (int i5 = 0; i5 < sizeInBytes; i5++) {
                if ((i5 & 1) == 0) {
                    i2 = 236;
                } else {
                    i2 = 17;
                }
                bitArray.appendBits(i2, 8);
            }
            if (bitArray.getSize() == i3) {
                return;
            } else {
                throw new WriterException("Bits size does not equal capacity");
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data bits cannot fit in the QR Code");
        sb.append(bitArray.getSize());
        sb.append(" > ");
        sb.append(i3);
        throw new WriterException(StringBuilderCache.release(sb));
    }

    public static boolean willFit(int i, Version version, ErrorCorrectionLevel errorCorrectionLevel) {
        if (version.getTotalCodewords() - version.getECBlocksForLevel(errorCorrectionLevel).getTotalECCodewords() >= (i + 7) / 8) {
            return true;
        }
        return false;
    }

    public static void append8BitBytes(String str, BitArray bitArray, String str2) throws WriterException, UnsupportedEncodingException {
        try {
            for (byte b : str.getBytes(str2)) {
                bitArray.appendBits(b, 8);
            }
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.qr.enc1.Encoder", "append8BitBytes", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new WriterException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.tt.miniapp.component.nativeview.camera.qrcode.encoder.QRCode encode(java.lang.String r8, com.tt.miniapp.component.nativeview.camera.qrcode.decoder.ErrorCorrectionLevel r9, java.util.Map<com.tt.miniapp.component.nativeview.camera.qrcode.EncodeHintType, ?> r10) throws com.tt.miniapp.component.nativeview.camera.qrcode.WriterException, java.io.UnsupportedEncodingException {
        /*
            if (r10 == 0) goto L87
            com.tt.miniapp.component.nativeview.camera.qrcode.EncodeHintType r0 = com.tt.miniapp.component.nativeview.camera.qrcode.EncodeHintType.CHARACTER_SET
            boolean r0 = r10.containsKey(r0)
            if (r0 == 0) goto L87
            r2 = 1
            com.tt.miniapp.component.nativeview.camera.qrcode.EncodeHintType r0 = com.tt.miniapp.component.nativeview.camera.qrcode.EncodeHintType.CHARACTER_SET
            java.lang.Object r0 = r10.get(r0)
            java.lang.String r1 = r0.toString()
        L15:
            com.tt.miniapp.component.nativeview.camera.qrcode.decoder.Mode r6 = chooseMode(r8, r1)
            com.tt.miniapp.component.nativeview.camera.qrcode.BitArray r7 = new com.tt.miniapp.component.nativeview.camera.qrcode.BitArray
            r7.<init>()
            com.tt.miniapp.component.nativeview.camera.qrcode.decoder.Mode r3 = com.tt.miniapp.component.nativeview.camera.qrcode.decoder.Mode.BYTE
            if (r6 != r3) goto L2d
            if (r2 == 0) goto L2d
            com.tt.miniapp.component.nativeview.camera.qrcode.CharacterSetECI r0 = com.tt.miniapp.component.nativeview.camera.qrcode.CharacterSetECI.getCharacterSetECIByName(r1)
            if (r0 == 0) goto L2d
            appendECI(r0, r7)
        L2d:
            if (r10 == 0) goto L50
            com.tt.miniapp.component.nativeview.camera.qrcode.EncodeHintType r0 = com.tt.miniapp.component.nativeview.camera.qrcode.EncodeHintType.GS1_FORMAT
            boolean r0 = r10.containsKey(r0)
            if (r0 == 0) goto L50
            com.tt.miniapp.component.nativeview.camera.qrcode.EncodeHintType r0 = com.tt.miniapp.component.nativeview.camera.qrcode.EncodeHintType.GS1_FORMAT
            java.lang.Object r0 = r10.get(r0)
            java.lang.String r0 = r0.toString()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L50
            com.tt.miniapp.component.nativeview.camera.qrcode.decoder.Mode r0 = com.tt.miniapp.component.nativeview.camera.qrcode.decoder.Mode.FNC1_FIRST_POSITION
            appendModeInfo(r0, r7)
        L50:
            appendModeInfo(r6, r7)
            com.tt.miniapp.component.nativeview.camera.qrcode.BitArray r2 = new com.tt.miniapp.component.nativeview.camera.qrcode.BitArray
            r2.<init>()
            appendBytes(r8, r6, r2, r1)
            if (r10 == 0) goto L8b
            com.tt.miniapp.component.nativeview.camera.qrcode.EncodeHintType r1 = com.tt.miniapp.component.nativeview.camera.qrcode.EncodeHintType.QR_VERSION
            boolean r0 = r10.containsKey(r1)
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r10.get(r1)
            java.lang.String r0 = r0.toString()
            int r0 = java.lang.Integer.parseInt(r0)
            com.tt.miniapp.component.nativeview.camera.qrcode.decoder.Version r5 = com.tt.miniapp.component.nativeview.camera.qrcode.decoder.Version.getVersionForNumber(r0)
            int r0 = calculateBitsNeeded(r6, r7, r2, r5)
            boolean r0 = willFit(r0, r5, r9)
            if (r0 != 0) goto L8f
            com.tt.miniapp.component.nativeview.camera.qrcode.WriterException r1 = new com.tt.miniapp.component.nativeview.camera.qrcode.WriterException
            java.lang.String r0 = "Data too big for requested version"
            r1.<init>(r0)
            throw r1
        L87:
            r2 = 0
            java.lang.String r1 = "ISO-8859-1"
            goto L15
        L8b:
            com.tt.miniapp.component.nativeview.camera.qrcode.decoder.Version r5 = recommendVersion(r9, r6, r7, r2)
        L8f:
            com.tt.miniapp.component.nativeview.camera.qrcode.BitArray r4 = new com.tt.miniapp.component.nativeview.camera.qrcode.BitArray
            r4.<init>()
            r4.appendBitArray(r7)
            if (r6 != r3) goto Le4
            int r0 = r2.getSizeInBytes()
        L9d:
            appendLengthInfo(r0, r5, r6, r4)
            r4.appendBitArray(r2)
            com.tt.miniapp.component.nativeview.camera.qrcode.decoder.Version$ECBlocks r3 = r5.getECBlocksForLevel(r9)
            int r2 = r5.getTotalCodewords()
            int r0 = r3.getTotalECCodewords()
            int r2 = r2 - r0
            terminateBits(r2, r4)
            int r1 = r5.getTotalCodewords()
            int r0 = r3.getNumBlocks()
            com.tt.miniapp.component.nativeview.camera.qrcode.BitArray r3 = interleaveWithECBytes(r4, r1, r2, r0)
            com.tt.miniapp.component.nativeview.camera.qrcode.encoder.QRCode r2 = new com.tt.miniapp.component.nativeview.camera.qrcode.encoder.QRCode
            r2.<init>()
            r2.setECLevel(r9)
            r2.setMode(r6)
            r2.setVersion(r5)
            int r0 = r5.getDimensionForVersion()
            com.tt.miniapp.component.nativeview.camera.qrcode.encoder.ByteMatrix r1 = new com.tt.miniapp.component.nativeview.camera.qrcode.encoder.ByteMatrix
            r1.<init>(r0, r0)
            int r0 = chooseMaskPattern(r3, r9, r5, r1)
            r2.setMaskPattern(r0)
            com.tt.miniapp.component.nativeview.camera.qrcode.encoder.MatrixUtil.buildMatrix(r3, r9, r5, r0, r1)
            r2.setMatrix(r1)
            return r2
        Le4:
            int r0 = r8.length()
            goto L9d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.camera.qrcode.encoder.Encoder.encode(java.lang.String, com.tt.miniapp.component.nativeview.camera.qrcode.decoder.ErrorCorrectionLevel, java.util.Map):com.tt.miniapp.component.nativeview.camera.qrcode.encoder.QRCode");
    }

    public static int calculateBitsNeeded(Mode mode, BitArray bitArray, BitArray bitArray2, Version version) {
        return bitArray.getSize() + mode.getCharacterCountBits(version) + bitArray2.getSize();
    }

    public static int chooseMaskPattern(BitArray bitArray, ErrorCorrectionLevel errorCorrectionLevel, Version version, ByteMatrix byteMatrix) throws WriterException {
        int i = UserPublishActiveness.INVALID_VALUE;
        int i2 = -1;
        int i3 = 0;
        do {
            MatrixUtil.buildMatrix(bitArray, errorCorrectionLevel, version, i3, byteMatrix);
            int iCalculateMaskPenalty = calculateMaskPenalty(byteMatrix);
            if (iCalculateMaskPenalty < i) {
                i2 = i3;
                i = iCalculateMaskPenalty;
            }
            i3++;
        } while (i3 < 8);
        return i2;
    }

    public static Version recommendVersion(ErrorCorrectionLevel errorCorrectionLevel, Mode mode, BitArray bitArray, BitArray bitArray2) {
        return chooseVersion(calculateBitsNeeded(mode, bitArray, bitArray2, chooseVersion(calculateBitsNeeded(mode, bitArray, bitArray2, Version.getVersionForNumber(1)), errorCorrectionLevel)), errorCorrectionLevel);
    }

    public static void appendBytes(String str, Mode mode, BitArray bitArray, String str2) throws WriterException, UnsupportedEncodingException {
        int i = AnonymousClass1.$SwitchMap$com$tt$miniapp$component$nativeview$camera$qrcode$decoder$Mode[mode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        appendKanjiBytes(str, bitArray);
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid mode: ");
                    sb.append(mode);
                    throw new WriterException(StringBuilderCache.release(sb));
                }
                append8BitBytes(str, bitArray, str2);
                return;
            }
            appendAlphanumericBytes(str, bitArray);
            return;
        }
        appendNumericBytes(str, bitArray);
    }

    public static void appendLengthInfo(int i, Version version, Mode mode, BitArray bitArray) throws WriterException {
        int characterCountBits = mode.getCharacterCountBits(version);
        int i2 = 1 << characterCountBits;
        if (i < i2) {
            bitArray.appendBits(i, characterCountBits);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(" is bigger than ");
        sb.append(i2 - 1);
        throw new WriterException(StringBuilderCache.release(sb));
    }

    public static BitArray interleaveWithECBytes(BitArray bitArray, int i, int i2, int i3) throws WriterException {
        if (bitArray.getSizeInBytes() == i2) {
            ArrayList arrayList = new ArrayList(i3);
            int i4 = 0;
            int iMax = 0;
            int iMax2 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                getNumDataBytesAndNumECBytesForBlockID(i, i2, i3, i5, iArr, iArr2);
                int i6 = iArr[0];
                byte[] bArr = new byte[i6];
                bitArray.toBytes(i4 * 8, bArr, 0, i6);
                byte[] bArrGenerateECBytes = generateECBytes(bArr, iArr2[0]);
                arrayList.add(new BlockPair(bArr, bArrGenerateECBytes));
                iMax = Math.max(iMax, i6);
                iMax2 = Math.max(iMax2, bArrGenerateECBytes.length);
                i4 += iArr[0];
            }
            if (i2 == i4) {
                BitArray bitArray2 = new BitArray();
                for (int i7 = 0; i7 < iMax; i7++) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        byte[] dataBytes = ((BlockPair) it.next()).getDataBytes();
                        if (i7 < dataBytes.length) {
                            bitArray2.appendBits(dataBytes[i7], 8);
                        }
                    }
                }
                for (int i8 = 0; i8 < iMax2; i8++) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        byte[] errorCorrectionBytes = ((BlockPair) it2.next()).getErrorCorrectionBytes();
                        if (i8 < errorCorrectionBytes.length) {
                            bitArray2.appendBits(errorCorrectionBytes[i8], 8);
                        }
                    }
                }
                if (i == bitArray2.getSizeInBytes()) {
                    return bitArray2;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Interleaving error: ");
                sb.append(i);
                sb.append(" and ");
                sb.append(bitArray2.getSizeInBytes());
                sb.append(" differ.");
                throw new WriterException(StringBuilderCache.release(sb));
            }
            throw new WriterException("Data bytes does not match offset");
        }
        throw new WriterException("Number of bits and data bytes does not match");
    }

    public static void getNumDataBytesAndNumECBytesForBlockID(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws WriterException {
        if (i4 < i3) {
            int i5 = i % i3;
            int i6 = i3 - i5;
            int i7 = i / i3;
            int i8 = i7 + 1;
            int i9 = i2 / i3;
            int i10 = i9 + 1;
            int i11 = i7 - i9;
            int i12 = i8 - i10;
            if (i11 == i12) {
                if (i3 == i6 + i5) {
                    if (i == ((i9 + i11) * i6) + ((i10 + i12) * i5)) {
                        if (i4 < i6) {
                            iArr[0] = i9;
                            iArr2[0] = i11;
                            return;
                        } else {
                            iArr[0] = i10;
                            iArr2[0] = i12;
                            return;
                        }
                    }
                    throw new WriterException("Total bytes mismatch");
                }
                throw new WriterException("RS blocks mismatch");
            }
            throw new WriterException("EC bytes mismatch");
        }
        throw new WriterException("Block ID too large");
    }
}
