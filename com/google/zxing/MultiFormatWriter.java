package com.google.zxing;

import X.AbstractC1779090wHw;
import X.AbstractC1779100wHx;
import X.C1778300wGf;
import X.C1779030wHq;
import X.InterfaceC1779070wHu;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.google.zxing.oned.Code128Writer;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.encoder.ByteMatrix;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes30.dex */
public final class MultiFormatWriter implements InterfaceC1779070wHu {
    public BitMatrix encode(String str, BarcodeFormat barcodeFormat, int i, int i2) {
        return encode(str, barcodeFormat, i, i2, null);
    }

    @Override // X.InterfaceC1779070wHu
    public BitMatrix encode(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) {
        InterfaceC1779070wHu c1779030wHq;
        switch (C1778300wGf.LIZ[barcodeFormat.ordinal()]) {
            case 1:
                c1779030wHq = new AbstractC1779090wHw() { // from class: X.0wHr
                    @Override // X.AbstractC1779100wHx
                    public final Collection<BarcodeFormat> LJ() {
                        return Collections.singleton(BarcodeFormat.EAN_8);
                    }

                    @Override // X.AbstractC1779100wHx
                    public final boolean[] LIZJ(String str2) {
                        int length = str2.length();
                        if (length != 7) {
                            if (length == 8) {
                                try {
                                    if (!AbstractC1778980wHl.LJFF(str2)) {
                                        throw new IllegalArgumentException("Contents do not pass checksum");
                                    }
                                } catch (FormatException unused) {
                                    throw new IllegalArgumentException("Illegal contents");
                                }
                            } else {
                                throw new IllegalArgumentException("Requested contents should be 7 or 8 digits long, but got ".concat(String.valueOf(length)));
                            }
                        } else {
                            try {
                                int iLJIILIIL = AbstractC1778980wHl.LJIILIIL(str2);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str2);
                                sb.append(iLJIILIIL);
                                str2 = StringBuilderCache.release(sb);
                            } catch (FormatException e) {
                                throw new IllegalArgumentException(e);
                            }
                        }
                        AbstractC1779100wHx.LIZIZ(str2);
                        boolean[] zArr = new boolean[67];
                        int iLIZ = AbstractC1779100wHx.LIZ(zArr, 0, AbstractC1778980wHl.LIZLLL, true);
                        for (int i3 = 0; i3 <= 3; i3++) {
                            iLIZ += AbstractC1779100wHx.LIZ(zArr, iLIZ, AbstractC1778980wHl.LJI[Character.digit(str2.charAt(i3), 10)], false);
                        }
                        int iLIZ2 = iLIZ + AbstractC1779100wHx.LIZ(zArr, iLIZ, AbstractC1778980wHl.LJ, false);
                        for (int i4 = 4; i4 <= 7; i4++) {
                            iLIZ2 += AbstractC1779100wHx.LIZ(zArr, iLIZ2, AbstractC1778980wHl.LJI[Character.digit(str2.charAt(i4), 10)], true);
                        }
                        AbstractC1779100wHx.LIZ(zArr, iLIZ2, AbstractC1778980wHl.LIZLLL, true);
                        return zArr;
                    }
                };
                break;
            case 2:
                c1779030wHq = new AbstractC1779090wHw() { // from class: X.0wHp
                    @Override // X.AbstractC1779100wHx
                    public final Collection<BarcodeFormat> LJ() {
                        return Collections.singleton(BarcodeFormat.UPC_E);
                    }

                    @Override // X.AbstractC1779100wHx
                    public final boolean[] LIZJ(String str2) {
                        int length = str2.length();
                        if (length != 7) {
                            if (length == 8) {
                                try {
                                    if (!AbstractC1778980wHl.LJFF(C1779010wHo.LJIILJJIL(str2))) {
                                        throw new IllegalArgumentException("Contents do not pass checksum");
                                    }
                                } catch (FormatException unused) {
                                    throw new IllegalArgumentException("Illegal contents");
                                }
                            } else {
                                throw new IllegalArgumentException("Requested contents should be 7 or 8 digits long, but got ".concat(String.valueOf(length)));
                            }
                        } else {
                            try {
                                int iLJIILIIL = AbstractC1778980wHl.LJIILIIL(C1779010wHo.LJIILJJIL(str2));
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str2);
                                sb.append(iLJIILIIL);
                                str2 = StringBuilderCache.release(sb);
                            } catch (FormatException e) {
                                throw new IllegalArgumentException(e);
                            }
                        }
                        AbstractC1779100wHx.LIZIZ(str2);
                        int iDigit = Character.digit(str2.charAt(0), 10);
                        if (iDigit != 0 && iDigit != 1) {
                            throw new IllegalArgumentException("Number system must be 0 or 1");
                        }
                        int i3 = C1779010wHo.LJIIJ[iDigit][Character.digit(str2.charAt(7), 10)];
                        boolean[] zArr = new boolean[51];
                        int iLIZ = AbstractC1779100wHx.LIZ(zArr, 0, AbstractC1778980wHl.LIZLLL, true);
                        for (int i4 = 1; i4 <= 6; i4++) {
                            int iDigit2 = Character.digit(str2.charAt(i4), 10);
                            if (((i3 >> (6 - i4)) & 1) == 1) {
                                iDigit2 += 10;
                            }
                            iLIZ += AbstractC1779100wHx.LIZ(zArr, iLIZ, AbstractC1778980wHl.LJII[iDigit2], false);
                        }
                        AbstractC1779100wHx.LIZ(zArr, iLIZ, AbstractC1778980wHl.LJFF, false);
                        return zArr;
                    }
                };
                break;
            case 3:
                c1779030wHq = new C1779030wHq();
                break;
            case 4:
                c1779030wHq = new InterfaceC1779070wHu() { // from class: X.0wHs
                    public final C1779030wHq LIZ = new C1779030wHq();

                    @Override // X.InterfaceC1779070wHu
                    public final BitMatrix encode(String str2, BarcodeFormat barcodeFormat2, int i3, int i4, Map<EncodeHintType, ?> map2) {
                        if (barcodeFormat2 == BarcodeFormat.UPC_A) {
                            return this.LIZ.encode("0".concat(String.valueOf(str2)), BarcodeFormat.EAN_13, i3, i4, map2);
                        }
                        throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(String.valueOf(barcodeFormat2)));
                    }
                };
                break;
            case 5:
                c1779030wHq = new QRCodeWriter();
                break;
            case 6:
                c1779030wHq = new AbstractC1779100wHx() { // from class: X.0wHi
                    @Override // X.AbstractC1779100wHx
                    public final Collection<BarcodeFormat> LJ() {
                        return Collections.singleton(BarcodeFormat.CODE_39);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:56:0x00e7  */
                    @Override // X.AbstractC1779100wHx
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean[] LIZJ(java.lang.String r13) {
                        /*
                            Method dump skipped, instructions count: 390
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1778950wHi.LIZJ(java.lang.String):boolean[]");
                    }

                    public static void LJFF(int i3, int[] iArr) {
                        int i4 = 0;
                        do {
                            int i5 = 1;
                            if (((1 << (8 - i4)) & i3) != 0) {
                                i5 = 2;
                            }
                            iArr[i4] = i5;
                            i4++;
                        } while (i4 < 9);
                    }
                };
                break;
            case 7:
                c1779030wHq = new AbstractC1779100wHx() { // from class: X.0wHg
                    @Override // X.AbstractC1779100wHx
                    public final Collection<BarcodeFormat> LJ() {
                        return Collections.singleton(BarcodeFormat.CODE_93);
                    }

                    @Override // X.AbstractC1779100wHx
                    public final boolean[] LIZJ(String str2) {
                        int length = str2.length();
                        StringBuilder sb = new StringBuilder(length << 1);
                        for (int i3 = 0; i3 < length; i3++) {
                            char cCharAt = str2.charAt(i3);
                            if (cCharAt == 0) {
                                sb.append("bU");
                            } else if (cCharAt <= 26) {
                                sb.append('a');
                                sb.append((char) ((cCharAt + 'A') - 1));
                            } else if (cCharAt <= 31) {
                                sb.append('b');
                                sb.append((char) ((cCharAt + 'A') - 27));
                            } else if (cCharAt != ' ' && cCharAt != '$' && cCharAt != '%' && cCharAt != '+') {
                                if (cCharAt <= ',') {
                                    sb.append('c');
                                    sb.append((char) ((cCharAt + 'A') - 33));
                                } else if (cCharAt <= '9') {
                                    sb.append(cCharAt);
                                } else if (cCharAt == ':') {
                                    sb.append("cZ");
                                } else if (cCharAt <= '?') {
                                    sb.append('b');
                                    sb.append((char) ((cCharAt + 'F') - 59));
                                } else if (cCharAt == '@') {
                                    sb.append("bV");
                                } else if (cCharAt <= 'Z') {
                                    sb.append(cCharAt);
                                } else if (cCharAt <= '_') {
                                    sb.append('b');
                                    sb.append((char) ((cCharAt + 'K') - 91));
                                } else if (cCharAt == '`') {
                                    sb.append("bW");
                                } else if (cCharAt <= 'z') {
                                    sb.append('d');
                                    sb.append((char) ((cCharAt + 'A') - 97));
                                } else if (cCharAt <= 127) {
                                    sb.append('b');
                                    sb.append((char) ((cCharAt + 'P') - 123));
                                } else {
                                    throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + cCharAt + "'");
                                }
                            } else {
                                sb.append(cCharAt);
                            }
                        }
                        String string = sb.toString();
                        int length2 = string.length();
                        if (length2 <= 80) {
                            boolean[] zArr = new boolean[((string.length() + 2 + 2) * 9) + 1];
                            LJFF(zArr, 0, C1778910wHe.LJ);
                            int i4 = 9;
                            for (int i5 = 0; i5 < length2; i5++) {
                                LJFF(zArr, i4, C1778910wHe.LIZLLL["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(string.charAt(i5))]);
                                i4 += 9;
                            }
                            int iLJI = LJI(20, string);
                            int[] iArr = C1778910wHe.LIZLLL;
                            LJFF(zArr, i4, iArr[iLJI]);
                            int i6 = i4 + 9;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(string);
                            sb2.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(iLJI));
                            LJFF(zArr, i6, iArr[LJI(15, StringBuilderCache.release(sb2))]);
                            int i7 = i6 + 9;
                            LJFF(zArr, i7, C1778910wHe.LJ);
                            zArr[i7 + 9] = true;
                            return zArr;
                        }
                        throw new IllegalArgumentException("Requested contents should be less than 80 digits long after converting to extended encoding, but got ".concat(String.valueOf(length2)));
                    }

                    public static int LJI(int i3, String str2) {
                        int iIndexOf = 0;
                        int i4 = 1;
                        for (int length = str2.length() - 1; length >= 0; length--) {
                            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str2.charAt(length)) * i4;
                            i4++;
                            if (i4 > i3) {
                                i4 = 1;
                            }
                        }
                        return iIndexOf % 47;
                    }

                    public static void LJFF(boolean[] zArr, int i3, int i4) {
                        int i5 = 0;
                        do {
                            boolean z = true;
                            int i6 = i3 + i5;
                            if (((1 << (8 - i5)) & i4) == 0) {
                                z = false;
                            }
                            zArr[i6] = z;
                            i5++;
                        } while (i5 < 9);
                    }
                };
                break;
            case 8:
                c1779030wHq = new Code128Writer();
                break;
            case 9:
                c1779030wHq = new AbstractC1779100wHx() { // from class: X.0wHj
                    public static final int[] LIZIZ = {1, 1, 1, 1};
                    public static final int[] LIZJ = {3, 1, 1};
                    public static final int[][] LIZLLL = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

                    @Override // X.AbstractC1779100wHx
                    public final Collection<BarcodeFormat> LJ() {
                        return Collections.singleton(BarcodeFormat.ITF);
                    }

                    @Override // X.AbstractC1779100wHx
                    public final boolean[] LIZJ(String str2) {
                        int length = str2.length();
                        if (length % 2 == 0) {
                            if (length <= 80) {
                                AbstractC1779100wHx.LIZIZ(str2);
                                boolean[] zArr = new boolean[(length * 9) + 9];
                                int iLIZ = AbstractC1779100wHx.LIZ(zArr, 0, LIZIZ, true);
                                for (int i3 = 0; i3 < length; i3 += 2) {
                                    int iDigit = Character.digit(str2.charAt(i3), 10);
                                    int iDigit2 = Character.digit(str2.charAt(i3 + 1), 10);
                                    int[] iArr = new int[10];
                                    int i4 = 0;
                                    do {
                                        int i5 = i4 * 2;
                                        int[][] iArr2 = LIZLLL;
                                        iArr[i5] = iArr2[iDigit][i4];
                                        iArr[i5 + 1] = iArr2[iDigit2][i4];
                                        i4++;
                                    } while (i4 < 5);
                                    iLIZ += AbstractC1779100wHx.LIZ(zArr, iLIZ, iArr, true);
                                }
                                AbstractC1779100wHx.LIZ(zArr, iLIZ, LIZJ, true);
                                return zArr;
                            }
                            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
                        }
                        throw new IllegalArgumentException("The length of the input should be even");
                    }
                };
                break;
            case 10:
                c1779030wHq = new InterfaceC1779070wHu() { // from class: X.0wJL
                    public static byte[][] LIZIZ(byte[][] bArr) {
                        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
                        for (int i3 = 0; i3 < bArr.length; i3++) {
                            int length = (bArr.length - i3) - 1;
                            for (int i4 = 0; i4 < bArr[0].length; i4++) {
                                bArr2[i4][length] = bArr[i3][i4];
                            }
                        }
                        return bArr2;
                    }

                    public static BitMatrix LIZ(byte[][] bArr, int i3) {
                        int i4 = i3 * 2;
                        BitMatrix bitMatrix = new BitMatrix(bArr[0].length + i4, bArr.length + i4);
                        int length = bitMatrix.d.length;
                        for (int i5 = 0; i5 < length; i5++) {
                            bitMatrix.d[i5] = 0;
                        }
                        int height = (bitMatrix.getHeight() - i3) - 1;
                        int i6 = 0;
                        while (i6 < bArr.length) {
                            byte[] bArr2 = bArr[i6];
                            for (int i7 = 0; i7 < bArr[0].length; i7++) {
                                if (bArr2[i7] == 1) {
                                    bitMatrix.LJII(i7 + i3, height);
                                }
                            }
                            i6++;
                            height--;
                        }
                        return bitMatrix;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:170:0x0300, code lost:
                    
                        if (r5 != null) goto L160;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:128:0x0200  */
                    @Override // X.InterfaceC1779070wHu
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final com.google.zxing.common.BitMatrix encode(java.lang.String r20, com.google.zxing.BarcodeFormat r21, int r22, int r23, java.util.Map<com.google.zxing.EncodeHintType, ?> r24) throws java.lang.NumberFormatException, com.google.zxing.WriterException {
                        /*
                            Method dump skipped, instructions count: 1184
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1779960wJL.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
                    }
                };
                break;
            case 11:
                c1779030wHq = new AbstractC1779100wHx() { // from class: X.0wHh
                    public static final char[] LIZIZ;
                    public static final char[] LIZJ = {'T', 'N', '*', 'E'};
                    public static final char[] LIZLLL = {'/', ':', '+', '.'};
                    public static final char LJ;

                    @Override // X.AbstractC1779100wHx
                    public final Collection<BarcodeFormat> LJ() {
                        return Collections.singleton(BarcodeFormat.CODABAR);
                    }

                    static {
                        char[] cArr = {'A', 'B', 'C', 'D'};
                        LIZIZ = cArr;
                        LJ = cArr[0];
                    }

                    @Override // X.AbstractC1779100wHx
                    public final boolean[] LIZJ(String str2) {
                        int i3;
                        int length = str2.length();
                        char c = LJ;
                        if (length < 2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(c);
                            sb.append(str2);
                            sb.append(c);
                            str2 = StringBuilderCache.release(sb);
                        } else {
                            char upperCase = Character.toUpperCase(str2.charAt(0));
                            char upperCase2 = Character.toUpperCase(str2.charAt(str2.length() - 1));
                            char[] cArr = LIZIZ;
                            boolean zLJ = C1778920wHf.LJ(upperCase, cArr);
                            boolean zLJ2 = C1778920wHf.LJ(upperCase2, cArr);
                            char[] cArr2 = LIZJ;
                            boolean zLJ3 = C1778920wHf.LJ(upperCase, cArr2);
                            boolean zLJ4 = C1778920wHf.LJ(upperCase2, cArr2);
                            if (zLJ) {
                                if (!zLJ2) {
                                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str2));
                                }
                            } else if (zLJ3) {
                                if (!zLJ4) {
                                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str2));
                                }
                            } else if (!zLJ2 && !zLJ4) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(c);
                                sb2.append(str2);
                                sb2.append(c);
                                str2 = StringBuilderCache.release(sb2);
                            } else {
                                throw new IllegalArgumentException("Invalid start/end guards: ".concat(str2));
                            }
                        }
                        int i4 = 20;
                        for (int i5 = 1; i5 < str2.length() - 1; i5++) {
                            if (!Character.isDigit(str2.charAt(i5)) && str2.charAt(i5) != '-' && str2.charAt(i5) != '$') {
                                if (C1778920wHf.LJ(str2.charAt(i5), LIZLLL)) {
                                    i4 += 10;
                                } else {
                                    throw new IllegalArgumentException("Cannot encode : '" + str2.charAt(i5) + '\'');
                                }
                            } else {
                                i4 += 9;
                            }
                        }
                        boolean[] zArr = new boolean[i4 + (str2.length() - 1)];
                        int i6 = 0;
                        for (int i7 = 0; i7 < str2.length(); i7++) {
                            char upperCase3 = Character.toUpperCase(str2.charAt(i7));
                            if (i7 == 0 || i7 == str2.length() - 1) {
                                if (upperCase3 != '*') {
                                    if (upperCase3 != 'E') {
                                        if (upperCase3 != 'N') {
                                            if (upperCase3 == 'T') {
                                                upperCase3 = 'A';
                                            }
                                        } else {
                                            upperCase3 = 'B';
                                        }
                                    } else {
                                        upperCase3 = 'D';
                                    }
                                } else {
                                    upperCase3 = 'C';
                                }
                            }
                            int i8 = 0;
                            while (true) {
                                char[] cArr3 = C1778920wHf.LIZLLL;
                                if (i8 < cArr3.length) {
                                    if (upperCase3 == cArr3[i8]) {
                                        i3 = C1778920wHf.LJ[i8];
                                        break;
                                    }
                                    i8++;
                                } else {
                                    i3 = 0;
                                    break;
                                }
                            }
                            int i9 = 0;
                            boolean z = false;
                            boolean z2 = true;
                            while (true) {
                                zArr[i6] = z2;
                                i6++;
                                if (((i3 >> (6 - i9)) & 1) != 0 && !z) {
                                    z = true;
                                } else {
                                    z2 = !z2;
                                    i9++;
                                    z = false;
                                    if (i9 >= 7) {
                                        break;
                                    }
                                }
                            }
                            if (i7 < str2.length() - 1) {
                                zArr[i6] = false;
                                i6++;
                            }
                        }
                        return zArr;
                    }
                };
                break;
            case 12:
                c1779030wHq = new InterfaceC1779070wHu() { // from class: X.0wJf
                    @Override // X.InterfaceC1779070wHu
                    public final BitMatrix encode(String str2, BarcodeFormat barcodeFormat2, int i3, int i4, Map<EncodeHintType, ?> map2) {
                        C434501fo c434501fo;
                        int i5;
                        int i6;
                        BitMatrix bitMatrix;
                        boolean z;
                        boolean z2;
                        boolean z3;
                        if (!str2.isEmpty()) {
                            if (barcodeFormat2 == BarcodeFormat.DATA_MATRIX) {
                                if (i3 >= 0 && i4 >= 0) {
                                    SymbolShapeHint symbolShapeHint = SymbolShapeHint.FORCE_NONE;
                                    C434501fo c434501fo2 = null;
                                    if (map2 != null) {
                                        SymbolShapeHint symbolShapeHint2 = (SymbolShapeHint) map2.get(EncodeHintType.DATA_MATRIX_SHAPE);
                                        if (symbolShapeHint2 != null) {
                                            symbolShapeHint = symbolShapeHint2;
                                        }
                                        C434501fo c434501fo3 = (C434501fo) map2.get(EncodeHintType.MIN_SIZE);
                                        if (c434501fo3 == null) {
                                            c434501fo3 = null;
                                        }
                                        C434501fo c434501fo4 = (C434501fo) map2.get(EncodeHintType.MAX_SIZE);
                                        if (c434501fo4 != null) {
                                            c434501fo2 = c434501fo4;
                                        }
                                        c434501fo = c434501fo2;
                                        c434501fo2 = c434501fo3;
                                    } else {
                                        c434501fo = null;
                                    }
                                    InterfaceC1780270wJq[] interfaceC1780270wJqArr = {new InterfaceC1780270wJq() { // from class: X.0wJm
                                        @Override // X.InterfaceC1780270wJq
                                        public final void LIZ(C1780170wJg c1780170wJg) {
                                            int i7;
                                            String str3 = c1780170wJg.LIZ;
                                            int i8 = c1780170wJg.LJFF;
                                            int length = str3.length();
                                            if (i8 < length) {
                                                char cCharAt = str3.charAt(i8);
                                                i7 = 0;
                                                while (cCharAt >= '0' && cCharAt <= '9' && i8 < length) {
                                                    i7++;
                                                    i8++;
                                                    if (i8 < length) {
                                                        cCharAt = str3.charAt(i8);
                                                    }
                                                }
                                            } else {
                                                i7 = 0;
                                            }
                                            if (i7 >= 2) {
                                                char cCharAt2 = c1780170wJg.LIZ.charAt(c1780170wJg.LJFF);
                                                char cCharAt3 = c1780170wJg.LIZ.charAt(c1780170wJg.LJFF + 1);
                                                if (cCharAt2 >= '0' && cCharAt2 <= '9' && cCharAt3 >= '0' && cCharAt3 <= '9') {
                                                    c1780170wJg.LJ((char) (((cCharAt2 - '0') * 10) + (cCharAt3 - '0') + 130));
                                                    c1780170wJg.LJFF += 2;
                                                    return;
                                                } else {
                                                    throw new IllegalArgumentException("not digits: " + cCharAt2 + cCharAt3);
                                                }
                                            }
                                            char cLIZIZ = c1780170wJg.LIZIZ();
                                            int iLJ = C1757160viZ.LJ(c1780170wJg.LJFF, 0, c1780170wJg.LIZ);
                                            if (iLJ != 0) {
                                                if (iLJ != 1) {
                                                    if (iLJ != 2) {
                                                        if (iLJ != 3) {
                                                            if (iLJ != 4) {
                                                                if (iLJ == 5) {
                                                                    c1780170wJg.LJ((char) 231);
                                                                    c1780170wJg.LJI = 5;
                                                                    return;
                                                                }
                                                                throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(iLJ)));
                                                            }
                                                            c1780170wJg.LJ((char) 240);
                                                            c1780170wJg.LJI = 4;
                                                            return;
                                                        }
                                                        c1780170wJg.LJ((char) 238);
                                                        c1780170wJg.LJI = 3;
                                                        return;
                                                    }
                                                    c1780170wJg.LJ((char) 239);
                                                    c1780170wJg.LJI = 2;
                                                    return;
                                                }
                                                c1780170wJg.LJ((char) 230);
                                                c1780170wJg.LJI = 1;
                                                return;
                                            }
                                            if (C1757160viZ.LIZJ(cLIZIZ)) {
                                                c1780170wJg.LJ((char) 235);
                                                c1780170wJg.LJ((char) ((cLIZIZ - 128) + 1));
                                                c1780170wJg.LJFF++;
                                            } else {
                                                c1780170wJg.LJ((char) (cLIZIZ + 1));
                                                c1780170wJg.LJFF++;
                                            }
                                        }
                                    }, new C1780200wJj(), new C1780200wJj() { // from class: X.0wJo
                                        @Override // X.C1780200wJj
                                        public final int LIZJ() {
                                            return 2;
                                        }

                                        @Override // X.C1780200wJj
                                        public final int LIZIZ(StringBuilder sb, char c) {
                                            if (c == ' ') {
                                                sb.append((char) 3);
                                                return 1;
                                            }
                                            if (c >= '0') {
                                                if (c <= '9') {
                                                    sb.append((char) ((c - '0') + 4));
                                                    return 1;
                                                }
                                                if (c >= 'a' && c <= 'z') {
                                                    sb.append((char) ((c - 'a') + 14));
                                                    return 1;
                                                }
                                            }
                                            if (c < ' ') {
                                                sb.append((char) 0);
                                                sb.append(c);
                                                return 2;
                                            }
                                            if (c <= '/') {
                                                sb.append((char) 1);
                                                sb.append((char) (c - '!'));
                                                return 2;
                                            }
                                            if (c <= '@') {
                                                sb.append((char) 1);
                                                sb.append((char) ((c - ':') + 15));
                                                return 2;
                                            }
                                            if (c >= '[') {
                                                if (c <= '_') {
                                                    sb.append((char) 1);
                                                    sb.append((char) ((c - '[') + 22));
                                                    return 2;
                                                }
                                                if (c == '`') {
                                                    sb.append((char) 2);
                                                    sb.append((char) 0);
                                                    return 2;
                                                }
                                                if (c > 'Z') {
                                                    if (c <= 127) {
                                                        sb.append((char) 2);
                                                        sb.append((char) ((c - '{') + 27));
                                                        return 2;
                                                    }
                                                    sb.append("\u0001\u001e");
                                                    return LIZIZ(sb, (char) (c - 128)) + 2;
                                                }
                                            }
                                            sb.append((char) 2);
                                            sb.append((char) ((c - 'A') + 1));
                                            return 2;
                                        }
                                    }, new C1780200wJj() { // from class: X.0wJk
                                        @Override // X.C1780200wJj
                                        public final int LIZJ() {
                                            return 3;
                                        }

                                        @Override // X.C1780200wJj, X.InterfaceC1780270wJq
                                        public final void LIZ(C1780170wJg c1780170wJg) {
                                            StringBuilder sb = new StringBuilder();
                                            while (true) {
                                                if (!c1780170wJg.LIZJ()) {
                                                    break;
                                                }
                                                char cLIZIZ = c1780170wJg.LIZIZ();
                                                c1780170wJg.LJFF++;
                                                LIZIZ(sb, cLIZIZ);
                                                if (sb.length() % 3 == 0) {
                                                    C1780200wJj.LJ(c1780170wJg, sb);
                                                    if (C1757160viZ.LJ(c1780170wJg.LJFF, 3, c1780170wJg.LIZ) != 3) {
                                                        c1780170wJg.LJI = 0;
                                                        break;
                                                    }
                                                }
                                            }
                                            LIZLLL(c1780170wJg, sb);
                                        }

                                        @Override // X.C1780200wJj
                                        public final int LIZIZ(StringBuilder sb, char c) {
                                            if (c != '\r') {
                                                if (c != ' ') {
                                                    if (c != '*') {
                                                        if (c != '>') {
                                                            if (c >= '0') {
                                                                if (c <= '9') {
                                                                    sb.append((char) ((c - '0') + 4));
                                                                    return 1;
                                                                }
                                                                if (c >= 'A' && c <= 'Z') {
                                                                    sb.append((char) ((c - 'A') + 14));
                                                                    return 1;
                                                                }
                                                            }
                                                            C1757160viZ.LIZIZ(c);
                                                            throw null;
                                                        }
                                                        sb.append((char) 2);
                                                        return 1;
                                                    }
                                                    sb.append((char) 1);
                                                    return 1;
                                                }
                                                sb.append((char) 3);
                                                return 1;
                                            }
                                            sb.append((char) 0);
                                            return 1;
                                        }

                                        @Override // X.C1780200wJj
                                        public final void LIZLLL(C1780170wJg c1780170wJg, StringBuilder sb) {
                                            c1780170wJg.LIZLLL(c1780170wJg.LIZ());
                                            int iLIZ = c1780170wJg.LJII.LIZIZ - c1780170wJg.LIZ();
                                            c1780170wJg.LJFF -= sb.length();
                                            if ((c1780170wJg.LIZ.length() - c1780170wJg.LJIIIIZZ) - c1780170wJg.LJFF > 1 || iLIZ > 1 || (c1780170wJg.LIZ.length() - c1780170wJg.LJIIIIZZ) - c1780170wJg.LJFF != iLIZ) {
                                                c1780170wJg.LJ((char) 254);
                                            }
                                            if (c1780170wJg.LJI < 0) {
                                                c1780170wJg.LJI = 0;
                                            }
                                        }
                                    }, new InterfaceC1780270wJq() { // from class: X.0wJh
                                        public static String LIZIZ(CharSequence charSequence) {
                                            char cCharAt;
                                            char cCharAt2;
                                            StringBuilder sb = (StringBuilder) charSequence;
                                            int length = sb.length();
                                            if (length != 0) {
                                                char cCharAt3 = 0;
                                                char cCharAt4 = sb.charAt(0);
                                                if (length >= 2) {
                                                    cCharAt = sb.charAt(1);
                                                } else {
                                                    cCharAt = 0;
                                                }
                                                if (length >= 3) {
                                                    cCharAt2 = sb.charAt(2);
                                                    if (length >= 4) {
                                                        cCharAt3 = sb.charAt(3);
                                                    }
                                                } else {
                                                    cCharAt2 = 0;
                                                }
                                                int i7 = (cCharAt4 << 18) + (cCharAt << '\f') + (cCharAt2 << 6) + cCharAt3;
                                                char c = (char) ((i7 >> 16) & 255);
                                                char c2 = (char) ((i7 >> 8) & 255);
                                                char c3 = (char) (i7 & 255);
                                                StringBuilder sb2 = new StringBuilder(3);
                                                sb2.append(c);
                                                if (length >= 2) {
                                                    sb2.append(c2);
                                                    if (length >= 3) {
                                                        sb2.append(c3);
                                                    }
                                                }
                                                return sb2.toString();
                                            }
                                            throw new IllegalStateException("StringBuilder must not be empty");
                                        }

                                        /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
                                        
                                            r3.append((char) 31);
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
                                        
                                            r4 = r3.length();
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
                                        
                                            if (r4 != 0) goto L23;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
                                        
                                            return;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
                                        
                                            if (r4 != 1) goto L28;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
                                        
                                            r10.LIZLLL(r10.LIZ());
                                            r8 = r10.LJII.LIZIZ - r10.LIZ();
                                            r1 = (r10.LIZ.length() - r10.LJIIIIZZ) - r10.LJFF;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
                                        
                                            if (r1 <= r8) goto L45;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:27:0x007d, code lost:
                                        
                                            r10.LIZLLL(r10.LIZ() + 1);
                                            r8 = r10.LJII.LIZIZ - r10.LIZ();
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:28:0x0090, code lost:
                                        
                                            if (r4 <= 4) goto L31;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:30:0x0099, code lost:
                                        
                                            throw new java.lang.IllegalStateException("Count must not exceed 4");
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:31:0x009a, code lost:
                                        
                                            r4 = r4 - 1;
                                            r3 = LIZIZ(r3);
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a5, code lost:
                                        
                                            if ((!r10.LIZJ()) == false) goto L35;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
                                        
                                            if (r4 > 2) goto L43;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:35:0x00aa, code lost:
                                        
                                            r5 = false;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:36:0x00ab, code lost:
                                        
                                            if (r4 > 2) goto L38;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:38:0x00ae, code lost:
                                        
                                            if (r5 == false) goto L43;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:40:0x00b1, code lost:
                                        
                                            r10.LIZLLL(r10.LIZ() + r4);
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:41:0x00c3, code lost:
                                        
                                            if ((r10.LJII.LIZIZ - r10.LIZ()) < 3) goto L38;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:42:0x00c5, code lost:
                                        
                                            r10.LIZLLL(r10.LIZ() + r3.length());
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:43:0x00d1, code lost:
                                        
                                            r10.LJ.append(r3);
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:44:0x00d7, code lost:
                                        
                                            r10.LJII = null;
                                            r10.LJFF -= r4;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:45:0x00df, code lost:
                                        
                                            if (r1 > r8) goto L31;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:46:0x00e1, code lost:
                                        
                                            if (r8 > 2) goto L31;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:48:0x00e5, code lost:
                                        
                                            return;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:49:0x00e6, code lost:
                                        
                                            r0 = move-exception;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:50:0x00e7, code lost:
                                        
                                            r10.LJI = 0;
                                         */
                                        /* JADX WARN: Code restructure failed: missing block: B:51:0x00e9, code lost:
                                        
                                            throw r0;
                                         */
                                        @Override // X.InterfaceC1780270wJq
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                            To view partially-correct add '--show-bad-code' argument
                                        */
                                        public final void LIZ(X.C1780170wJg r10) {
                                            /*
                                                Method dump skipped, instructions count: 238
                                                To view this dump add '--comments-level debug' option
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: X.C1780180wJh.LIZ(X.0wJg):void");
                                        }
                                    }, new InterfaceC1780270wJq() { // from class: X.0wJi
                                        @Override // X.InterfaceC1780270wJq
                                        public final void LIZ(C1780170wJg c1780170wJg) {
                                            boolean z4;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append((char) 0);
                                            while (true) {
                                                if (!c1780170wJg.LIZJ()) {
                                                    break;
                                                }
                                                sb.append(c1780170wJg.LIZIZ());
                                                int i7 = c1780170wJg.LJFF + 1;
                                                c1780170wJg.LJFF = i7;
                                                if (C1757160viZ.LJ(i7, 5, c1780170wJg.LIZ) != 5) {
                                                    c1780170wJg.LJI = 0;
                                                    break;
                                                }
                                            }
                                            int length = sb.length() - 1;
                                            int iLIZ = c1780170wJg.LIZ() + length + 1;
                                            c1780170wJg.LIZLLL(iLIZ);
                                            if (c1780170wJg.LJII.LIZIZ - iLIZ > 0) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (c1780170wJg.LIZJ() || z4) {
                                                if (length <= 249) {
                                                    sb.setCharAt(0, (char) length);
                                                } else if (length <= 1555) {
                                                    sb.setCharAt(0, (char) ((length / 250) + 249));
                                                    sb.insert(1, (char) (length % 250));
                                                } else {
                                                    throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(length)));
                                                }
                                            }
                                            int length2 = sb.length();
                                            for (int i8 = 0; i8 < length2; i8++) {
                                                int iCharAt = sb.charAt(i8) + (((c1780170wJg.LIZ() + 1) * 149) % 255) + 1;
                                                if (iCharAt > 255) {
                                                    iCharAt -= 256;
                                                }
                                                c1780170wJg.LJ((char) iCharAt);
                                            }
                                        }
                                    }};
                                    C1780170wJg c1780170wJg = new C1780170wJg(str2);
                                    c1780170wJg.LIZIZ = symbolShapeHint;
                                    c1780170wJg.LIZJ = c434501fo2;
                                    c1780170wJg.LIZLLL = c434501fo;
                                    if (str2.startsWith("[)>\u001e05\u001d") && str2.endsWith("\u001e\u0004")) {
                                        c1780170wJg.LJ((char) 236);
                                        c1780170wJg.LJIIIIZZ = 2;
                                        c1780170wJg.LJFF += 7;
                                    } else if (str2.startsWith("[)>\u001e06\u001d") && str2.endsWith("\u001e\u0004")) {
                                        c1780170wJg.LJ((char) 237);
                                        c1780170wJg.LJIIIIZZ = 2;
                                        c1780170wJg.LJFF += 7;
                                    }
                                    int i7 = 0;
                                    while (c1780170wJg.LIZJ()) {
                                        interfaceC1780270wJqArr[i7].LIZ(c1780170wJg);
                                        int i8 = c1780170wJg.LJI;
                                        if (i8 >= 0) {
                                            c1780170wJg.LJI = -1;
                                            i7 = i8;
                                        }
                                    }
                                    int iLIZ = c1780170wJg.LIZ();
                                    c1780170wJg.LIZLLL(c1780170wJg.LIZ());
                                    int i9 = c1780170wJg.LJII.LIZIZ;
                                    if (iLIZ < i9 && i7 != 0 && i7 != 5 && i7 != 4) {
                                        c1780170wJg.LJ((char) 254);
                                    }
                                    StringBuilder sb = c1780170wJg.LJ;
                                    if (sb.length() < i9) {
                                        sb.append((char) 129);
                                    }
                                    while (sb.length() < i9) {
                                        int length = (((sb.length() + 1) * 149) % 253) + 1 + 129;
                                        if (length > 254) {
                                            length -= 254;
                                        }
                                        sb.append((char) length);
                                    }
                                    String string = c1780170wJg.LJ.toString();
                                    C1780220wJl c1780220wJlLJFF = C1780220wJl.LJFF(string.length(), symbolShapeHint, c434501fo2, c434501fo);
                                    int length2 = string.length();
                                    int i10 = c1780220wJlLJFF.LIZIZ;
                                    if (length2 == i10) {
                                        StringBuilder sb2 = new StringBuilder(i10 + c1780220wJlLJFF.LIZJ);
                                        sb2.append(string);
                                        int iLIZJ = c1780220wJlLJFF.LIZJ();
                                        if (iLIZJ == 1) {
                                            sb2.append(C631690OjM.LIZ(c1780220wJlLJFF.LIZJ, string));
                                        } else {
                                            sb2.setLength(sb2.capacity());
                                            int[] iArr = new int[iLIZJ];
                                            int[] iArr2 = new int[iLIZJ];
                                            int i11 = 0;
                                            while (i11 < iLIZJ) {
                                                int i12 = i11 + 1;
                                                iArr[i11] = c1780220wJlLJFF.LIZ(i12);
                                                iArr2[i11] = c1780220wJlLJFF.LJII;
                                                i11 = i12;
                                            }
                                            for (int i13 = 0; i13 < iLIZJ; i13++) {
                                                StringBuilder sb3 = new StringBuilder(iArr[i13]);
                                                for (int i14 = i13; i14 < c1780220wJlLJFF.LIZIZ; i14 += iLIZJ) {
                                                    sb3.append(string.charAt(i14));
                                                }
                                                String strLIZ = C631690OjM.LIZ(iArr2[i13], sb3.toString());
                                                int i15 = i13;
                                                int i16 = 0;
                                                while (i15 < iArr2[i13] * iLIZJ) {
                                                    sb2.setCharAt(c1780220wJlLJFF.LIZIZ + i15, strLIZ.charAt(i16));
                                                    i15 += iLIZJ;
                                                    i16++;
                                                }
                                            }
                                        }
                                        C1780240wJn c1780240wJn = new C1780240wJn(c1780220wJlLJFF.LIZIZ() * c1780220wJlLJFF.LIZLLL, c1780220wJlLJFF.LJ() * c1780220wJlLJFF.LJ, sb2.toString());
                                        int i17 = 0;
                                        int i18 = 0;
                                        int i19 = 4;
                                        while (true) {
                                            int i20 = c1780240wJn.LIZIZ;
                                            if (i19 == i20 && i17 == 0) {
                                                c1780240wJn.LIZ(i20 - 1, 0, i18, 1);
                                                c1780240wJn.LIZ(c1780240wJn.LIZIZ - 1, 1, i18, 2);
                                                c1780240wJn.LIZ(c1780240wJn.LIZIZ - 1, 2, i18, 3);
                                                c1780240wJn.LIZ(0, c1780240wJn.LIZJ - 2, i18, 4);
                                                c1780240wJn.LIZ(0, c1780240wJn.LIZJ - 1, i18, 5);
                                                c1780240wJn.LIZ(1, c1780240wJn.LIZJ - 1, i18, 6);
                                                c1780240wJn.LIZ(2, c1780240wJn.LIZJ - 1, i18, 7);
                                                c1780240wJn.LIZ(3, c1780240wJn.LIZJ - 1, i18, 8);
                                                i18++;
                                            }
                                            int i21 = c1780240wJn.LIZIZ;
                                            if (i19 == i21 - 2 && i17 == 0 && c1780240wJn.LIZJ % 4 != 0) {
                                                c1780240wJn.LIZ(i21 - 3, 0, i18, 1);
                                                c1780240wJn.LIZ(c1780240wJn.LIZIZ - 2, 0, i18, 2);
                                                c1780240wJn.LIZ(c1780240wJn.LIZIZ - 1, 0, i18, 3);
                                                c1780240wJn.LIZ(0, c1780240wJn.LIZJ - 4, i18, 4);
                                                c1780240wJn.LIZ(0, c1780240wJn.LIZJ - 3, i18, 5);
                                                c1780240wJn.LIZ(0, c1780240wJn.LIZJ - 2, i18, 6);
                                                c1780240wJn.LIZ(0, c1780240wJn.LIZJ - 1, i18, 7);
                                                c1780240wJn.LIZ(1, c1780240wJn.LIZJ - 1, i18, 8);
                                                i18++;
                                            }
                                            int i22 = c1780240wJn.LIZIZ;
                                            if (i19 == i22 - 2 && i17 == 0 && c1780240wJn.LIZJ % 8 == 4) {
                                                c1780240wJn.LIZ(i22 - 3, 0, i18, 1);
                                                c1780240wJn.LIZ(c1780240wJn.LIZIZ - 2, 0, i18, 2);
                                                c1780240wJn.LIZ(c1780240wJn.LIZIZ - 1, 0, i18, 3);
                                                c1780240wJn.LIZ(0, c1780240wJn.LIZJ - 2, i18, 4);
                                                c1780240wJn.LIZ(0, c1780240wJn.LIZJ - 1, i18, 5);
                                                c1780240wJn.LIZ(1, c1780240wJn.LIZJ - 1, i18, 6);
                                                c1780240wJn.LIZ(2, c1780240wJn.LIZJ - 1, i18, 7);
                                                c1780240wJn.LIZ(3, c1780240wJn.LIZJ - 1, i18, 8);
                                                i18++;
                                            }
                                            int i23 = c1780240wJn.LIZIZ;
                                            if (i19 == i23 + 4 && i17 == 2 && c1780240wJn.LIZJ % 8 == 0) {
                                                c1780240wJn.LIZ(i23 - 1, 0, i18, 1);
                                                c1780240wJn.LIZ(c1780240wJn.LIZIZ - 1, c1780240wJn.LIZJ - 1, i18, 2);
                                                c1780240wJn.LIZ(0, c1780240wJn.LIZJ - 3, i18, 3);
                                                c1780240wJn.LIZ(0, c1780240wJn.LIZJ - 2, i18, 4);
                                                c1780240wJn.LIZ(0, c1780240wJn.LIZJ - 1, i18, 5);
                                                c1780240wJn.LIZ(1, c1780240wJn.LIZJ - 3, i18, 6);
                                                c1780240wJn.LIZ(1, c1780240wJn.LIZJ - 2, i18, 7);
                                                c1780240wJn.LIZ(1, c1780240wJn.LIZJ - 1, i18, 8);
                                                i18++;
                                            }
                                            do {
                                                if (i19 < c1780240wJn.LIZIZ && i17 >= 0 && c1780240wJn.LIZLLL[(c1780240wJn.LIZJ * i19) + i17] < 0) {
                                                    c1780240wJn.LIZIZ(i19, i17, i18);
                                                    i18++;
                                                }
                                                i19 -= 2;
                                                i17 += 2;
                                                if (i19 < 0) {
                                                    break;
                                                }
                                            } while (i17 < c1780240wJn.LIZJ);
                                            int i24 = i19 + 1;
                                            int i25 = i17 + 3;
                                            do {
                                                if (i24 >= 0) {
                                                    int i26 = c1780240wJn.LIZJ;
                                                    if (i25 < i26 && c1780240wJn.LIZLLL[(i26 * i24) + i25] < 0) {
                                                        c1780240wJn.LIZIZ(i24, i25, i18);
                                                        i18++;
                                                    }
                                                }
                                                i24 += 2;
                                                i25 -= 2;
                                                i5 = c1780240wJn.LIZIZ;
                                                if (i24 >= i5) {
                                                    break;
                                                }
                                            } while (i25 >= 0);
                                            i19 = i24 + 3;
                                            i17 = i25 + 1;
                                            if (i19 >= i5 && i17 >= (i6 = c1780240wJn.LIZJ)) {
                                                break;
                                            }
                                        }
                                        byte[] bArr = c1780240wJn.LIZLLL;
                                        if (bArr[((i5 - 1) * i6) + (i6 - 1)] < 0) {
                                            byte b = (byte) 1;
                                            bArr[((i5 - 1) * i6) + (i6 - 1)] = b;
                                            bArr[((i5 - 2) * i6) + (i6 - 2)] = b;
                                        }
                                        int iLIZIZ = c1780220wJlLJFF.LIZIZ() * c1780220wJlLJFF.LIZLLL;
                                        int iLJ = c1780220wJlLJFF.LJ() * c1780220wJlLJFF.LJ;
                                        ByteMatrix byteMatrix = new ByteMatrix(c1780220wJlLJFF.LIZLLL(), (c1780220wJlLJFF.LJ() * c1780220wJlLJFF.LJ) + (c1780220wJlLJFF.LJ() << 1));
                                        int i27 = 0;
                                        for (int i28 = 0; i28 < iLJ; i28++) {
                                            if (i28 % c1780220wJlLJFF.LJ == 0) {
                                                int i29 = 0;
                                                for (int i30 = 0; i30 < c1780220wJlLJFF.LIZLLL(); i30++) {
                                                    if (i30 % 2 == 0) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    byteMatrix.LIZIZ(i29, i27, z3);
                                                    i29++;
                                                }
                                                i27++;
                                            }
                                            int i31 = 0;
                                            for (int i32 = 0; i32 < iLIZIZ; i32++) {
                                                if (i32 % c1780220wJlLJFF.LIZLLL == 0) {
                                                    byteMatrix.LIZIZ(i31, i27, true);
                                                    i31++;
                                                }
                                                if (c1780240wJn.LIZLLL[(c1780240wJn.LIZJ * i28) + i32] == 1) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                byteMatrix.LIZIZ(i31, i27, z);
                                                i31++;
                                                int i33 = c1780220wJlLJFF.LIZLLL;
                                                if (i32 % i33 == i33 - 1) {
                                                    if (i28 % 2 == 0) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    byteMatrix.LIZIZ(i31, i27, z2);
                                                    i31++;
                                                }
                                            }
                                            i27++;
                                            int i34 = c1780220wJlLJFF.LJ;
                                            if (i28 % i34 == i34 - 1) {
                                                int i35 = 0;
                                                for (int i36 = 0; i36 < c1780220wJlLJFF.LIZLLL(); i36++) {
                                                    byteMatrix.LIZIZ(i35, i27, true);
                                                    i35++;
                                                }
                                                i27++;
                                            }
                                        }
                                        int width = byteMatrix.getWidth();
                                        int height = byteMatrix.getHeight();
                                        int iMax = Math.max(i3, width);
                                        int iMax2 = Math.max(i4, height);
                                        int iMin = Math.min(iMax / width, iMax2 / height);
                                        int i37 = (iMax - (width * iMin)) / 2;
                                        int i38 = (iMax2 - (height * iMin)) / 2;
                                        if (i4 >= height && i3 >= width) {
                                            bitMatrix = new BitMatrix(i3, i4);
                                        } else {
                                            bitMatrix = new BitMatrix(width, height);
                                            i37 = 0;
                                            i38 = 0;
                                        }
                                        int length3 = bitMatrix.d.length;
                                        for (int i39 = 0; i39 < length3; i39++) {
                                            bitMatrix.d[i39] = 0;
                                        }
                                        int i40 = 0;
                                        while (i40 < height) {
                                            int i41 = i37;
                                            int i42 = 0;
                                            while (i42 < width) {
                                                if (byteMatrix.get(i42, i40) == 1) {
                                                    bitMatrix.LJIIIIZZ(i41, i38, iMin, iMin);
                                                }
                                                i42++;
                                                i41 += iMin;
                                            }
                                            i40++;
                                            i38 += iMin;
                                        }
                                        return bitMatrix;
                                    }
                                    throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
                                }
                                throw new IllegalArgumentException("Requested dimensions can't be negative: " + i3 + 'x' + i4);
                            }
                            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(barcodeFormat2)));
                        }
                        throw new IllegalArgumentException("Found empty contents");
                    }
                };
                break;
            case 13:
                c1779030wHq = new InterfaceC1779070wHu() { // from class: X.0wJ1
                    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x00f4  */
                    /* JADX WARN: Removed duplicated region for block: B:81:0x0167 A[PHI: r2 r14
                      0x0167: PHI (r2v1 java.nio.charset.Charset) = (r2v0 java.nio.charset.Charset), (r2v34 java.nio.charset.Charset) binds: [B:3:0x0007, B:11:0x0037] A[DONT_GENERATE, DONT_INLINE]
                      0x0167: PHI (r14v1 int) = (r14v0 int), (r14v6 int) binds: [B:3:0x0007, B:11:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // X.InterfaceC1779070wHu
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final com.google.zxing.common.BitMatrix encode(java.lang.String r18, com.google.zxing.BarcodeFormat r19, int r20, int r21, java.util.Map<com.google.zxing.EncodeHintType, ?> r22) throws java.lang.NumberFormatException {
                        /*
                            Method dump skipped, instructions count: 1088
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1779760wJ1.encode(java.lang.String, com.google.zxing.BarcodeFormat, int, int, java.util.Map):com.google.zxing.common.BitMatrix");
                    }
                };
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format ".concat(String.valueOf(barcodeFormat)));
        }
        return c1779030wHq.encode(str, barcodeFormat, i, i2, map);
    }
}
