package com.huawei.agconnect.config.impl;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class Hex {
    public static final char[] HEX_CODE = "0123456789ABCDEF".toCharArray();

    public static byte[] decodeHex(char[] cArr) {
        if ((cArr.length & 1) != 0) {
            throw new IllegalArgumentException("Odd number of characters.");
        }
        byte[] bArr = new byte[cArr.length >> 1];
        int i = 0;
        int i2 = 0;
        while (i < cArr.length) {
            int iDigit = Character.digit(cArr[i], 16);
            if (iDigit == -1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Illegal hexadecimal character at index ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            int i3 = i + 1;
            int iDigit2 = Character.digit(cArr[i3], 16);
            if (iDigit2 == -1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Illegal hexadecimal character at index ");
                sb2.append(i3);
                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
            }
            i = i3 + 1;
            bArr[i2] = (byte) (((iDigit << 4) | iDigit2) & 255);
            i2++;
        }
        return bArr;
    }

    public static byte[] decodeHexString(String str) {
        return decodeHex(str.toCharArray());
    }

    public static String encodeHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            char[] cArr = HEX_CODE;
            sb.append(cArr[(b >> 4) & 15]);
            sb.append(cArr[b & 15]);
        }
        return sb.toString();
    }
}
