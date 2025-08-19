package com.loc;

import java.text.SimpleDateFormat;

/* loaded from: classes3.dex */
public final class eq {
    public static SimpleDateFormat a;
    public static String b;

    public static String a(byte[] bArr, String str) {
        StringBuilder sb = new StringBuilder();
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (int i = 0; i < bArr.length; i++) {
            String hexString = Integer.toHexString(bArr[i] & 255);
            if (hexString.length() < 2) {
                sb.append("0");
            }
            sb.append(hexString);
            if (str.length() > 0 && i < bArr.length - 1) {
                sb.append(str);
            }
        }
        return sb.toString();
    }

    public static byte[] a(long j) {
        byte[] bArr = new byte[6];
        int i = 0;
        do {
            bArr[i] = (byte) ((j >> (((6 - i) - 1) * 8)) & 255);
            i++;
        } while (i < 6);
        return bArr;
    }
}
