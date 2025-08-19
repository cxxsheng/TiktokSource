package com.google.zxing.pdf417.decoder;

import com.google.zxing.FormatException;
import java.math.BigInteger;

/* loaded from: classes49.dex */
public final class DecodedBitStreamParser {
    public static final char[] LIZ = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();
    public static final char[] LIZIZ = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();
    public static final BigInteger[] LIZJ;

    public enum Mode {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        LIZJ = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = LIZJ;
            if (i < bigIntegerArr2.length) {
                bigIntegerArr2[i] = bigIntegerArr2[i - 1].multiply(bigIntegerValueOf);
                i++;
            } else {
                return;
            }
        }
    }

    public static String LIZ(int i, int[] iArr) throws FormatException {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i2 = 0; i2 < i; i2++) {
            bigIntegerAdd = bigIntegerAdd.add(LIZJ[(i - i2) - 1].multiply(BigInteger.valueOf(iArr[i2])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw FormatException.getFormatInstance();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(int[] r7, int r8, java.lang.StringBuilder r9) {
        /*
            r0 = 15
            int[] r6 = new int[r0]
            r5 = 0
            r4 = 0
            r3 = 0
        L7:
            r0 = r7[r5]
            if (r8 >= r0) goto L44
            if (r4 != 0) goto L44
            int r2 = r8 + 1
            r1 = r7[r8]
            if (r2 != r0) goto L14
            r4 = 1
        L14:
            r0 = 900(0x384, float:1.261E-42)
            if (r1 >= r0) goto L32
            r6[r3] = r1
            int r3 = r3 + 1
        L1c:
            int r0 = r3 % 15
            if (r0 == 0) goto L26
            r0 = 902(0x386, float:1.264E-42)
            if (r1 == r0) goto L26
            if (r4 == 0) goto L30
        L26:
            if (r3 <= 0) goto L30
            java.lang.String r0 = LIZ(r3, r6)
            r9.append(r0)
            r3 = 0
        L30:
            r8 = r2
            goto L7
        L32:
            if (r1 == r0) goto L40
            r0 = 901(0x385, float:1.263E-42)
            if (r1 == r0) goto L40
            r0 = 928(0x3a0, float:1.3E-42)
            if (r1 == r0) goto L40
            switch(r1) {
                case 922: goto L40;
                case 923: goto L40;
                case 924: goto L40;
                default: goto L3f;
            }
        L3f:
            goto L1c
        L40:
            int r2 = r2 + (-1)
            r4 = 1
            goto L1c
        L44:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.LIZIZ(int[], int, java.lang.StringBuilder):int");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x0030. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0033. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f4 A[PHI: r0 r11
      0x00f4: PHI (r0v27 char) = (r0v3 char), (r0v3 char), (r0v3 char), (r0v28 char) binds: [B:76:0x00fd, B:62:0x00d4, B:51:0x00b4, B:72:0x00f2] A[DONT_GENERATE, DONT_INLINE]
      0x00f4: PHI (r11v15 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode) = 
      (r11v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
      (r11v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
      (r11v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
      (r11v16 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
     binds: [B:76:0x00fd, B:62:0x00d4, B:51:0x00b4, B:72:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZJ(int[] r12, int r13, java.lang.StringBuilder r14) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.LIZJ(int[], int, java.lang.StringBuilder):int");
    }
}
