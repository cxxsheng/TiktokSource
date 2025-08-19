package com.coremedia.iso;

import java.io.ByteArrayOutputStream;

/* loaded from: classes3.dex */
public class Hex {
    public static final char[] DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String encodeHex(byte[] bArr) {
        return encodeHex(bArr, 0);
    }

    public static byte[] decodeHex(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        while (i < str.length()) {
            int i2 = i + 2;
            byteArrayOutputStream.write(Integer.parseInt(str.substring(i, i2), 16));
            i = i2;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static String encodeHex(byte[] bArr, int i) {
        int i2;
        int length = bArr.length;
        int i3 = length << 1;
        if (i > 0) {
            i2 = length / i;
        } else {
            i2 = 0;
        }
        char[] cArr = new char[i3 + i2];
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            if (i > 0 && i5 % i == 0 && i4 > 0) {
                cArr[i4] = '-';
                i4++;
            }
            int i6 = i4 + 1;
            char[] cArr2 = DIGITS;
            byte b = bArr[i5];
            cArr[i4] = cArr2[(b & 240) >>> 4];
            i4 = i6 + 1;
            cArr[i6] = cArr2[b & 15];
        }
        return new String(cArr);
    }
}
