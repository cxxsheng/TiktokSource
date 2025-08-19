package ms.bd.c;

import O.O;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class h {
    public static final String a = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "842398", new byte[]{8, 20, 98, 99, 35, 9, 28, 61, 74, 73, 2, 26, 108, 105, 41, 31, 10, 39, 80, 87, 28, 0, 118, Byte.MAX_VALUE, 63, 21, 58, 23, 96, 103, 44, 48, 70, 79, 15, 37, 48, 25, 110, 109, 38, 38, 80, 85, 21, 59, 46, 3, 116, 123, 48, 44, 17, 22, 84, 124, 111, 64, 53, 52, 113, 111, 10, 8});
    public static final String b = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "d90652", new byte[]{40});

    public static String a(String str) {
        return (str == null || str.length() <= 0) ? str : str.replaceAll((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "6f2f6d", new byte[]{27, 47}), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "27c51e", new byte[]{110})).replaceAll((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "1fa1b0", new byte[]{111}), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "383ace", new byte[]{29})).replaceAll(b, "");
    }

    public static String a(byte[] bArr) {
        String str;
        try {
            StringBuilder sb = new StringBuilder();
            int length = bArr.length % 3;
            if (length > 0) {
                bArr = Arrays.copyOf(bArr, (bArr.length + 3) - length);
                str = "";
                while (length < 3) {
                    str = str + b;
                    length++;
                }
            } else {
                str = "";
            }
            for (int i = 0; i < bArr.length; i += 3) {
                byte b2 = bArr[i];
                byte b3 = bArr[i + 1];
                byte b4 = bArr[i + 2];
                int i2 = (b2 >> 2) & 63;
                int i3 = ((b2 << 4) | (b3 >> 4)) & 63;
                String str2 = a;
                sb.append(str2.charAt(i2));
                sb.append(str2.charAt(i3));
                sb.append(str2.charAt(((b3 << 2) | (b4 >> 6)) & 63));
                sb.append(str2.charAt(b4 & 63));
            }
            String string = sb.toString();
            return string.substring(0, string.length() - str.length()) + str;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String b(String str) {
        if (str == null || str.length() <= 0) {
            return str;
        }
        int length = 4 - (str.length() % 4);
        String str2 = length != 1 ? length != 2 ? "" : (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ce5325", new byte[]{47, 58}) : b;
        new StringBuilder();
        return O.C(str.replaceAll((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "2216fb", new byte[]{110}), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "6d2014", new byte[]{108})).replaceAll((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "12941b", new byte[]{31}), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "972a9c", new byte[]{103})), str2);
    }

    public static byte[] c(String str) {
        try {
            int length = (str.length() * 3) / 4;
            byte[] bArr = new byte[length];
            int length2 = str.length();
            String str2 = "";
            for (int i = 0; i < 2; i++) {
                if (str.charAt((length2 - 1) - i) == b.charAt(0)) {
                    str2 = str2 + a.charAt(0);
                }
            }
            String str3 = str.substring(0, length2 - str2.length()) + str2;
            int i2 = 0;
            int i3 = 0;
            while (i2 < str3.length()) {
                String str4 = a;
                int iIndexOf = str4.indexOf(str3.charAt(i2));
                int iIndexOf2 = str4.indexOf(str3.charAt(i2 + 1));
                int iIndexOf3 = str4.indexOf(str3.charAt(i2 + 2));
                int iIndexOf4 = (str4.indexOf(str3.charAt(i2 + 3)) | (iIndexOf3 << 6)) & 255;
                bArr[i3] = (byte) (((iIndexOf << 2) | (iIndexOf2 >> 4)) & 255);
                bArr[i3 + 1] = (byte) (((iIndexOf2 << 4) | (iIndexOf3 >> 2)) & 255);
                bArr[i3 + 2] = (byte) iIndexOf4;
                i2 += 4;
                i3 += 3;
            }
            return Arrays.copyOfRange(bArr, 0, length - str2.length());
        } catch (Throwable unused) {
            return new byte[0];
        }
    }
}
