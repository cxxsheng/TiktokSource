package com.huawei.secure.android.common.encrypt.aes;

import O.O;
import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public final class AesGcm {
    public static boolean isBuildVersionHigherThan19() {
        return true;
    }

    public static AlgorithmParameterSpec getGcmAlgorithmParams(byte[] bArr) {
        return new GCMParameterSpec(128, bArr);
    }

    public static int a(byte[] bArr) {
        if (bArr[12] == 58) {
            return 12;
        }
        return -1;
    }

    public static byte[] b(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length - 12];
        System.arraycopy(bArr, 12, bArr2, 0, bArr.length - 12);
        return bArr2;
    }

    public static byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[12];
        System.arraycopy(bArr, 0, bArr2, 0, 12);
        return bArr2;
    }

    public static String b(String str) {
        if (!TextUtils.isEmpty(str) && str.length() >= 24) {
            return str.substring(0, 24);
        }
        b.b("AesGcm", "IV is invalid.");
        return "";
    }

    public static String a(String str) {
        if (!TextUtils.isEmpty(str) && str.length() >= 24) {
            return str.substring(24);
        }
        return "";
    }

    public static byte[] decrypt(byte[] bArr, byte[] bArr2) {
        return decrypt(b(bArr), bArr2, c(bArr));
    }

    public static byte[] encrypt(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException {
        byte[] bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(12);
        return a(bArrGenerateSecureRandom, encrypt(bArr, bArr2, bArrGenerateSecureRandom));
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static String decryptWithCryptHead(byte[] bArr, byte[] bArr2) {
        try {
            return new String(decryptWithCryptHeadReturnByte(bArr, bArr2), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            b.b("AesGcm", "UnsupportedEncodingException");
            return "";
        }
    }

    public static String decrypt(String str, String str2) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !isBuildVersionHigherThan19()) {
            return "";
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
        if (bArrHexStr2ByteArray.length < 16) {
            b.b("AesGcm", "key length is not right");
            return "";
        }
        return decrypt(str, bArrHexStr2ByteArray);
    }

    public static byte[] decryptWithCryptHeadReturnByte(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null && bArr2.length >= 16) {
            byte[] bArrD = AesCbc.d(bArr);
            if (bArrD.length == 0) {
                return new byte[0];
            }
            int iA = a(bArrD);
            if (iA >= 0) {
                byte[] bArrCopyOf = Arrays.copyOf(bArrD, iA);
                int length = (bArrD.length - bArrCopyOf.length) - 1;
                byte[] bArr3 = new byte[length];
                System.arraycopy(bArrD, iA + 1, bArr3, 0, length);
                return decrypt(bArr3, bArr2, bArrCopyOf);
            }
            b.b("AesGcm", " gcm cipherText data missing colon");
            return new byte[0];
        }
        return new byte[0];
    }

    public static String decryptWithCryptHead(String str, byte[] bArr) throws UnsupportedEncodingException {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16) {
            String strC = AesCbc.c(str);
            if ("".equals(strC)) {
                return "";
            }
            int iIndexOf = strC.indexOf(58);
            if (iIndexOf >= 0) {
                return decrypt(HexUtil.byteArray2HexStr(HexUtil.hexStr2ByteArray(strC.substring(iIndexOf + 1))), bArr, HexUtil.hexStr2ByteArray(strC.substring(0, iIndexOf)));
            }
            b.b("AesGcm", " gcm cipherText data missing colon");
        }
        return "";
    }

    public static String encrypt(String str, byte[] bArr) {
        byte[] bArrGenerateSecureRandom;
        byte[] bArrA;
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16 || !isBuildVersionHigherThan19() || (bArrA = a(str, bArr, (bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(12)))) == null || bArrA.length == 0) {
            return "";
        }
        String strByteArray2HexStr = HexUtil.byteArray2HexStr(bArrGenerateSecureRandom);
        String strByteArray2HexStr2 = HexUtil.byteArray2HexStr(bArrA);
        new StringBuilder();
        return O.C(strByteArray2HexStr, strByteArray2HexStr2);
    }

    public static String decrypt(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16 && isBuildVersionHigherThan19()) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                String strB = b(str);
                String strA = a(str);
                if (!TextUtils.isEmpty(strB) && !TextUtils.isEmpty(strA)) {
                    cipher.init(2, secretKeySpec, getGcmAlgorithmParams(HexUtil.hexStr2ByteArray(strB)));
                    return new String(cipher.doFinal(HexUtil.hexStr2ByteArray(strA)), "UTF-8");
                }
                b.b("AesGcm", "ivParameter or encrypedWord is null");
                return "";
            } catch (UnsupportedEncodingException | GeneralSecurityException e) {
                b.b("AesGcm", O.C("GCM decrypt data exception: ", e.getMessage()));
            }
        }
        return "";
    }

    public static String encrypt(String str, String str2) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !isBuildVersionHigherThan19()) {
            return "";
        }
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
        if (bArrHexStr2ByteArray.length < 16) {
            b.b("AesGcm", "key length is not right");
            return "";
        }
        return encrypt(str, bArrHexStr2ByteArray);
    }

    public static String encrypt(String str, byte[] bArr, byte[] bArr2) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16 && bArr2 != null && bArr2.length >= 12 && isBuildVersionHigherThan19()) {
            return HexUtil.byteArray2HexStr(a(str, bArr, bArr2));
        }
        b.b("AesGcm", "gcm encrypt param is not right");
        return "";
    }

    public static byte[] a(String str, byte[] bArr, byte[] bArr2) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16 && bArr2 != null && bArr2.length >= 12 && isBuildVersionHigherThan19()) {
            try {
                return encrypt(str.getBytes("UTF-8"), bArr, bArr2);
            } catch (UnsupportedEncodingException e) {
                b.b("AesGcm", O.C("GCM encrypt data error", e.getMessage()));
                return new byte[0];
            }
        }
        b.b("AesGcm", "gcm encrypt param is not right");
        return new byte[0];
    }

    public static byte[] decrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr != null && bArr.length != 0 && bArr2 != null && bArr2.length >= 16 && isBuildVersionHigherThan19()) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(2, secretKeySpec, getGcmAlgorithmParams(bArr3));
                return cipher.doFinal(bArr);
            } catch (GeneralSecurityException e) {
                b.b("AesGcm", O.C("GCM decrypt data exception: ", e.getMessage()));
                return new byte[0];
            }
        }
        return new byte[0];
    }

    public static String decrypt(String str, byte[] bArr, byte[] bArr2) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16 && bArr2 != null && bArr2.length >= 12 && isBuildVersionHigherThan19()) {
            try {
                return new String(decrypt(HexUtil.hexStr2ByteArray(str), bArr, bArr2), "UTF-8");
            } catch (UnsupportedEncodingException e) {
                b.b("AesGcm", O.C("GCM decrypt data exception: ", e.getMessage()));
            }
        }
        return "";
    }

    public static byte[] encrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr != null && bArr.length != 0 && bArr2 != null && bArr2.length >= 16 && bArr3 != null && bArr3.length >= 12 && isBuildVersionHigherThan19()) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(1, secretKeySpec, getGcmAlgorithmParams(bArr3));
                return cipher.doFinal(bArr);
            } catch (GeneralSecurityException e) {
                b.b("AesGcm", O.C("GCM encrypt data error", e.getMessage()));
                return new byte[0];
            }
        }
        b.b("AesGcm", "gcm encrypt param is not right");
        return new byte[0];
    }

    public static String decrypt(String str, String str2, String str3) throws UnsupportedEncodingException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && isBuildVersionHigherThan19()) {
            byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
            byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str3);
            if (bArrHexStr2ByteArray.length >= 16 && bArrHexStr2ByteArray2.length >= 12) {
                return decrypt(str, bArrHexStr2ByteArray, bArrHexStr2ByteArray2);
            }
            b.b("AesGcm", "key length or iv length is not right");
            return "";
        }
        b.b("AesGcm", "gcm decrypt param is not right");
        return "";
    }

    public static String encrypt(String str, String str2, String str3) throws UnsupportedEncodingException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && isBuildVersionHigherThan19()) {
            byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
            byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str3);
            if (bArrHexStr2ByteArray.length >= 16 && str3.length() >= 12) {
                return encrypt(str, bArrHexStr2ByteArray, bArrHexStr2ByteArray2);
            }
            b.b("AesGcm", "key length or iv length is not right");
            return "";
        }
        b.b("AesGcm", "gcm encrypt parameter is not right");
        return "";
    }
}
