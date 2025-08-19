package com.ta.a.c;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public class c {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String f() {
        byte[] bytes = "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn".getBytes();
        for (byte b = 0; b < 32; b = (byte) (b + 1)) {
            try {
                bytes[b] = (byte) (bytes[b] + b);
            } catch (Exception unused) {
                return null;
            }
        }
        return a(bytes);
    }

    public static String d(String str) {
        return a(f(), str);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static byte[] m1043a(byte[] bArr) throws NoSuchAlgorithmException {
        if (bArr != null) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(bArr);
                return messageDigest.digest();
            } catch (Exception e) {
                g.a("", e, new Object[0]);
                return null;
            }
        }
        return null;
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            char[] cArr = a;
            sb.append(cArr[(bArr[i] & 240) >>> 4]);
            sb.append(cArr[bArr[i] & 15]);
        }
        return sb.toString();
    }

    public static String a(String str, String str2) {
        try {
            byte[] bArrA = a(str.getBytes(), str2.getBytes());
            if (bArrA != null) {
                return a(bArrA);
            }
            return "0000000000000000";
        } catch (Exception e) {
            g.m1044a("", e);
            return "0000000000000000";
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException {
        byte[] bArr3 = new byte[64];
        byte[] bArr4 = new byte[64];
        int i = 0;
        do {
            bArr3[i] = 54;
            bArr4[i] = 92;
            i++;
        } while (i < 64);
        byte[] bArr5 = new byte[64];
        if (bArr.length > 64) {
            bArr = m1043a(bArr);
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr5[i2] = bArr[i2];
        }
        if (bArr.length < 64) {
            for (int length = bArr.length; length < 64; length++) {
                bArr5[length] = 0;
            }
        }
        byte[] bArr6 = new byte[64];
        int i3 = 0;
        do {
            bArr6[i3] = (byte) (bArr5[i3] ^ bArr3[i3]);
            i3++;
        } while (i3 < 64);
        byte[] bArr7 = new byte[bArr2.length + 64];
        int i4 = 0;
        do {
            bArr7[i4] = bArr6[i4];
            i4++;
        } while (i4 < 64);
        for (int i5 = 0; i5 < bArr2.length; i5++) {
            bArr7[i5 + 64] = bArr2[i5];
        }
        byte[] bArrM1043a = m1043a(bArr7);
        byte[] bArr8 = new byte[64];
        int i6 = 0;
        do {
            bArr8[i6] = (byte) (bArr5[i6] ^ bArr4[i6]);
            i6++;
        } while (i6 < 64);
        byte[] bArr9 = new byte[bArrM1043a.length + 64];
        int i7 = 0;
        do {
            bArr9[i7] = bArr8[i7];
            i7++;
        } while (i7 < 64);
        for (int i8 = 0; i8 < bArrM1043a.length; i8++) {
            bArr9[i8 + 64] = bArrM1043a[i8];
        }
        return m1043a(bArr9);
    }
}
