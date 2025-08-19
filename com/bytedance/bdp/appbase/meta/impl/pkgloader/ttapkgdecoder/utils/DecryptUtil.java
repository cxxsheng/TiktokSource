package com.bytedance.bdp.appbase.meta.impl.pkgloader.ttapkgdecoder.utils;

import com.bytedance.security.Sword.Sword;
import java.nio.charset.StandardCharsets;

/* loaded from: classes4.dex */
public class DecryptUtil {
    public static final Integer GRAIN_SIZE = 1024;
    public static final Integer INTERVAL = 8;
    public static final Integer HEAD_ENC_LENGTH = 64;
    public static final Integer ENC_METHOD = 3;

    public static Boolean isIntrealEncFile(String str) {
        boolean z;
        if (!str.endsWith(".js") && !str.endsWith(".json") && !str.endsWith(".ttml") && !str.endsWith(".wxml") && !str.endsWith(".wxss") && !str.endsWith(".ttss")) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static byte[] Decrypt(byte[] bArr, byte[] bArr2) {
        return Sword.clientUnpackedNaked(bArr, bArr.length, ENC_METHOD.intValue(), bArr2);
    }

    public static int bytesToInt(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static void headEncDecrypt(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        Integer num = HEAD_ENC_LENGTH;
        if (length >= num.intValue()) {
            length = num.intValue();
        }
        Decrypt(bArr, 0, length, bArr2);
    }

    public static void intervalDecrypt(byte[] bArr, byte[] bArr2) {
        Integer num;
        Integer num2;
        int length = bArr.length;
        int i = 0;
        while (true) {
            num = GRAIN_SIZE;
            int iIntValue = num.intValue();
            num2 = INTERVAL;
            if (i >= length / (iIntValue * num2.intValue())) {
                break;
            }
            Decrypt(bArr, num.intValue() * i * num2.intValue(), num.intValue(), bArr2);
            i++;
        }
        int iIntValue2 = length % (num.intValue() * num2.intValue());
        if (iIntValue2 > num.intValue()) {
            Decrypt(bArr, length - iIntValue2, num.intValue(), bArr2);
        } else {
            if (iIntValue2 == 0) {
                return;
            }
            Decrypt(bArr, length - iIntValue2, iIntValue2, bArr2);
        }
    }

    public static byte[] Decrypt(byte[] bArr, int i, byte[] bArr2) {
        Decrypt(bArr, 0, i, bArr2);
        return bArr;
    }

    public static String bytesToString(byte[] bArr, int i, int i2) {
        return new String(bArr, i, i2, StandardCharsets.UTF_8);
    }

    public static byte[] Decrypt(byte[] bArr, int i, int i2, byte[] bArr2) {
        if (i2 == 0) {
            return bArr;
        }
        byte[] bArr3 = new byte[i2];
        System.arraycopy(bArr, i, bArr3, 0, i2);
        System.arraycopy(Sword.clientUnpackedNaked(bArr3, i2, ENC_METHOD.intValue(), bArr2), 0, bArr, i, i2);
        return bArr;
    }
}
