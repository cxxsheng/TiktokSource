package com.bytedance.pangle.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public final class f {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String a(String str) {
        return a(str.getBytes());
    }

    public static String a(byte[] bArr) throws NoSuchAlgorithmException {
        int length;
        if (bArr != null && bArr.length > 0) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(bArr);
                byte[] bArrDigest = messageDigest.digest();
                if (bArrDigest == null || (length = bArrDigest.length) <= 0) {
                    return null;
                }
                char[] cArr = new char[length << 1];
                int i = 0;
                for (byte b : bArrDigest) {
                    int i2 = i + 1;
                    char[] cArr2 = a;
                    cArr[i] = cArr2[(b >>> 4) & 15];
                    i = i2 + 1;
                    cArr[i2] = cArr2[b & 15];
                }
                return new String(cArr);
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
