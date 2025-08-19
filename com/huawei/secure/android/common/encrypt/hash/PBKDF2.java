package com.huawei.secure.android.common.encrypt.hash;

import O.O;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/* loaded from: classes3.dex */
public abstract class PBKDF2 {
    public static String pbkdf2Encrypt(String str) {
        return pbkdf2Encrypt(str, 10000);
    }

    public static String pbkdf2EncryptNew(String str) {
        return pbkdf2EncryptNew(str, 10000);
    }

    public static boolean validatePassword(String str, String str2) {
        return validatePassword(str, str2, 10000);
    }

    public static boolean validatePasswordNew(String str, String str2) {
        return validatePasswordNew(str, str2, 10000);
    }

    public static String pbkdf2Encrypt(String str, int i) {
        return pbkdf2Encrypt(str, EncryptUtil.generateSecureRandom(8), i, 32);
    }

    public static String pbkdf2EncryptNew(String str, int i) {
        return pbkdf2EncryptNew(str, EncryptUtil.generateSecureRandom(16), i, 32);
    }

    public static boolean a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return false;
        }
        int length = bArr.length ^ bArr2.length;
        for (int i = 0; i < bArr.length && i < bArr2.length; i++) {
            length |= bArr[i] ^ bArr2[i];
        }
        if (length != 0) {
            return false;
        }
        return true;
    }

    public static boolean validatePassword(String str, String str2, int i) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str2.length() < 16) {
            return false;
        }
        return a(pbkdf2(str.toCharArray(), HexUtil.hexStr2ByteArray(str2.substring(0, 16)), i, 256), HexUtil.hexStr2ByteArray(str2.substring(16)));
    }

    public static boolean validatePasswordNew(String str, String str2, int i) {
        byte[] bArrPbkdf2SHA256;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str2.length() < 32) {
            return false;
        }
        String strSubstring = str2.substring(0, 32);
        String strSubstring2 = str2.substring(32);
        if (Build.VERSION.SDK_INT < 26) {
            bArrPbkdf2SHA256 = pbkdf2(str.toCharArray(), HexUtil.hexStr2ByteArray(strSubstring), i, 256);
        } else {
            bArrPbkdf2SHA256 = pbkdf2SHA256(str.toCharArray(), HexUtil.hexStr2ByteArray(strSubstring), i, 256);
        }
        return a(bArrPbkdf2SHA256, HexUtil.hexStr2ByteArray(strSubstring2));
    }

    public static byte[] pbkdf2(char[] cArr, byte[] bArr, int i, int i2) {
        return a(cArr, bArr, i, i2, false);
    }

    public static byte[] pbkdf2SHA256(char[] cArr, byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[0];
        if (Build.VERSION.SDK_INT < 26) {
            b.b("PBKDF2", "system version not high than 26");
            return bArr2;
        }
        return a(cArr, bArr, i, i2, true);
    }

    public static String pbkdf2Encrypt(String str, byte[] bArr, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            b.b("PBKDF2", "pwd is null.");
            return "";
        }
        if (i < 1000) {
            b.b("PBKDF2", "iterations times is not enough.");
            return "";
        }
        if (bArr != null && bArr.length >= 8) {
            if (i2 < 32) {
                b.b("PBKDF2", "cipherLen length is not enough");
                return "";
            }
            byte[] bArrPbkdf2 = pbkdf2(str.toCharArray(), bArr, i, i2 * 8);
            new StringBuilder();
            return O.C(HexUtil.byteArray2HexStr(bArr), HexUtil.byteArray2HexStr(bArrPbkdf2));
        }
        b.b("PBKDF2", "salt parameter is null or length is not enough");
        return "";
    }

    public static String pbkdf2EncryptNew(String str, byte[] bArr, int i, int i2) {
        byte[] bArrPbkdf2SHA256;
        if (TextUtils.isEmpty(str)) {
            b.b("PBKDF2", "pwd is null.");
            return "";
        }
        if (i < 1000) {
            b.b("PBKDF2", "iterations times is not enough.");
            return "";
        }
        if (bArr != null && bArr.length >= 16) {
            if (i2 < 32) {
                b.b("PBKDF2", "cipherLen length is not enough");
                return "";
            }
            if (Build.VERSION.SDK_INT < 26) {
                b.c("PBKDF2", "sha 1");
                bArrPbkdf2SHA256 = pbkdf2(str.toCharArray(), bArr, i, i2 * 8);
            } else {
                b.c("PBKDF2", "sha 256");
                bArrPbkdf2SHA256 = pbkdf2SHA256(str.toCharArray(), bArr, i, i2 * 8);
            }
            new StringBuilder();
            return O.C(HexUtil.byteArray2HexStr(bArr), HexUtil.byteArray2HexStr(bArrPbkdf2SHA256));
        }
        b.b("PBKDF2", "salt parameter is null or length is not enough");
        return "";
    }

    public static byte[] a(char[] cArr, byte[] bArr, int i, int i2, boolean z) throws NoSuchAlgorithmException {
        SecretKeyFactory secretKeyFactory;
        try {
            PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr, bArr, i, i2);
            if (!z) {
                secretKeyFactory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            } else {
                secretKeyFactory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            }
            return secretKeyFactory.generateSecret(pBEKeySpec).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            b.b("PBKDF2", O.C("pbkdf exception : ", e.getMessage()));
            return new byte[0];
        }
    }
}
