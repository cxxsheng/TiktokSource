package com.huawei.secure.android.common.encrypt.aes;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public final class AesCbc {
    public static int a(byte[] bArr) {
        if (bArr[16] == 58) {
            return 16;
        }
        return -1;
    }

    public static byte[] b(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length - 16];
        System.arraycopy(bArr, 16, bArr2, 0, bArr.length - 16);
        return bArr2;
    }

    public static byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 0, bArr2, 0, 16);
        return bArr2;
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str) || str.indexOf("security:") == -1) {
            return "";
        }
        return str.substring(9);
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return str.substring(6, 12) + str.substring(16, 26) + str.substring(32, 48);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getIv exception : ");
            sb.append(e.getMessage());
            b.b("AesCbc", StringBuilderCache.release(sb));
            return "";
        }
    }

    public static byte[] d(byte[] bArr) {
        String str;
        try {
            str = new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stripCryptHead: exception : ");
            sb.append(e.getMessage());
            b.b("AesCbc", StringBuilderCache.release(sb));
            str = "";
        }
        if (!str.startsWith("security:")) {
            return new byte[0];
        }
        if (bArr.length > 9) {
            int length = bArr.length - 9;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 9, bArr2, 0, length);
            return bArr2;
        }
        return new byte[0];
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return str.substring(0, 6) + str.substring(12, 16) + str.substring(26, 32) + str.substring(48);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get encryptword exception : ");
            sb.append(e.getMessage());
            b.b("AesCbc", StringBuilderCache.release(sb));
            return "";
        }
    }

    public static byte[] decrypt(byte[] bArr, byte[] bArr2) {
        return decrypt(b(bArr), bArr2, c(bArr));
    }

    public static byte[] encrypt(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException {
        byte[] bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(16);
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
            b.b("AesCbc", "decryptWithCryptHead UnsupportedEncodingException ");
            return "";
        }
    }

    public static String decrypt(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16) {
            String strB = b(str);
            String strA = a(str);
            if (!TextUtils.isEmpty(strB) && !TextUtils.isEmpty(strA)) {
                return decrypt(strA, bArr, HexUtil.hexStr2ByteArray(strB));
            }
            b.b("AesCbc", "ivParameter or encrypedWord is null");
        }
        return "";
    }

    public static byte[] decryptWithCryptHeadReturnByte(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null && bArr2.length >= 16) {
            byte[] bArrD = d(bArr);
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
            b.b("AesCbc", " cbc cipherText data missing colon");
            return new byte[0];
        }
        return new byte[0];
    }

    public static String a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                return str2.substring(0, 6) + str.substring(0, 6) + str2.substring(6, 10) + str.substring(6, 16) + str2.substring(10, 16) + str.substring(16) + str2.substring(16);
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mix exception: ");
                sb.append(e.getMessage());
                b.b("AesCbc", StringBuilderCache.release(sb));
            }
        }
        return "";
    }

    public static String decrypt(String str, String str2) throws UnsupportedEncodingException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
            if (bArrHexStr2ByteArray.length < 16) {
                b.b("AesCbc", "key length is not right");
                return "";
            }
            return decrypt(str, bArrHexStr2ByteArray);
        }
        b.b("AesCbc", "content or key is null");
        return "";
    }

    public static String decryptWithCryptHead(String str, byte[] bArr) throws UnsupportedEncodingException {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16) {
            String strC = c(str);
            if ("".equals(strC)) {
                return "";
            }
            int iIndexOf = strC.indexOf(58);
            if (iIndexOf >= 0) {
                return decrypt(HexUtil.byteArray2HexStr(HexUtil.hexStr2ByteArray(strC.substring(iIndexOf + 1))), bArr, HexUtil.hexStr2ByteArray(strC.substring(0, iIndexOf)));
            }
            b.b("AesCbc", " cbc cipherText data missing colon");
        }
        return "";
    }

    public static String encrypt(String str, byte[] bArr) throws NoSuchAlgorithmException {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16) {
            byte[] bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(16);
            byte[] bArrA = a(str, bArr, bArrGenerateSecureRandom);
            if (bArrA == null || bArrA.length == 0) {
                return "";
            }
            return a(HexUtil.byteArray2HexStr(bArrGenerateSecureRandom), HexUtil.byteArray2HexStr(bArrA));
        }
        b.b("AesCbc", "cbc encrypt param is not right");
        return "";
    }

    public static String encrypt(String str, String str2) throws UnsupportedEncodingException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
            if (bArrHexStr2ByteArray.length < 16) {
                b.b("AesCbc", "key length is not right");
                return "";
            }
            return encrypt(str, bArrHexStr2ByteArray);
        }
        b.b("AesCbc", "cbc encrypt param is not right");
        return "";
    }

    public static byte[] a(String str, byte[] bArr, byte[] bArr2) {
        if (TextUtils.isEmpty(str)) {
            b.b("AesCbc", "cbc encrypt param is not right");
            return new byte[0];
        }
        try {
            return encrypt(str.getBytes("UTF-8"), bArr, bArr2);
        } catch (UnsupportedEncodingException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" cbc encrypt data error");
            sb.append(e.getMessage());
            b.b("AesCbc", StringBuilderCache.release(sb));
            return new byte[0];
        }
    }

    public static String encrypt(String str, byte[] bArr, byte[] bArr2) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16 && bArr2 != null && bArr2.length >= 16) {
            return HexUtil.byteArray2HexStr(a(str, bArr, bArr2));
        }
        b.b("AesCbc", "cbc encrypt param is not right");
        return "";
    }

    public static byte[] decrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr != null && bArr.length != 0 && bArr2 != null && bArr2.length >= 16 && bArr3 != null && bArr3.length >= 16) {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            try {
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
                return cipher.doFinal(bArr);
            } catch (InvalidAlgorithmParameterException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InvalidAlgorithmParameterException: ");
                sb.append(e.getMessage());
                b.b("AesCbc", StringBuilderCache.release(sb));
                return new byte[0];
            } catch (InvalidKeyException e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("InvalidKeyException: ");
                sb2.append(e2.getMessage());
                b.b("AesCbc", StringBuilderCache.release(sb2));
                return new byte[0];
            } catch (NoSuchAlgorithmException e3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("NoSuchAlgorithmException: ");
                sb3.append(e3.getMessage());
                b.b("AesCbc", StringBuilderCache.release(sb3));
                return new byte[0];
            } catch (BadPaddingException e4) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("BadPaddingException: ");
                sb4.append(e4.getMessage());
                b.b("AesCbc", StringBuilderCache.release(sb4));
                return new byte[0];
            } catch (IllegalBlockSizeException e5) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("IllegalBlockSizeException: ");
                sb5.append(e5.getMessage());
                b.b("AesCbc", StringBuilderCache.release(sb5));
                return new byte[0];
            } catch (NoSuchPaddingException e6) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("NoSuchPaddingException: ");
                sb6.append(e6.getMessage());
                b.b("AesCbc", StringBuilderCache.release(sb6));
                return new byte[0];
            }
        }
        b.b("AesCbc", "cbc decrypt param is not right");
        return new byte[0];
    }

    public static byte[] encrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr != null && bArr.length != 0 && bArr2 != null && bArr2.length >= 16 && bArr3 != null && bArr3.length >= 16) {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            try {
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(1, secretKeySpec, new IvParameterSpec(bArr3));
                return cipher.doFinal(bArr);
            } catch (InvalidAlgorithmParameterException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InvalidAlgorithmParameterException: ");
                sb.append(e.getMessage());
                b.b("AesCbc", StringBuilderCache.release(sb));
                return new byte[0];
            } catch (InvalidKeyException e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("InvalidKeyException: ");
                sb2.append(e2.getMessage());
                b.b("AesCbc", StringBuilderCache.release(sb2));
                return new byte[0];
            } catch (NoSuchAlgorithmException e3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("NoSuchAlgorithmException: ");
                sb3.append(e3.getMessage());
                b.b("AesCbc", StringBuilderCache.release(sb3));
                return new byte[0];
            } catch (BadPaddingException e4) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("BadPaddingException: ");
                sb4.append(e4.getMessage());
                b.b("AesCbc", StringBuilderCache.release(sb4));
                return new byte[0];
            } catch (IllegalBlockSizeException e5) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("IllegalBlockSizeException: ");
                sb5.append(e5.getMessage());
                b.b("AesCbc", StringBuilderCache.release(sb5));
                return new byte[0];
            } catch (NoSuchPaddingException e6) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("NoSuchPaddingException: ");
                sb6.append(e6.getMessage());
                b.b("AesCbc", StringBuilderCache.release(sb6));
                return new byte[0];
            }
        }
        b.b("AesCbc", "cbc encrypt param is not right");
        return new byte[0];
    }

    public static String decrypt(String str, byte[] bArr, byte[] bArr2) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16 && bArr2 != null && bArr2.length >= 16) {
            try {
                return new String(decrypt(HexUtil.hexStr2ByteArray(str), bArr, bArr2), "UTF-8");
            } catch (UnsupportedEncodingException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" cbc decrypt data error");
                sb.append(e.getMessage());
                b.b("AesCbc", StringBuilderCache.release(sb));
                return "";
            }
        }
        b.b("AesCbc", "cbc decrypt param is not right");
        return "";
    }

    public static String decrypt(String str, String str2, String str3) throws UnsupportedEncodingException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
            byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str3);
            if (bArrHexStr2ByteArray.length >= 16 && bArrHexStr2ByteArray2.length >= 16) {
                return decrypt(str, bArrHexStr2ByteArray, bArrHexStr2ByteArray2);
            }
            b.b("AesCbc", "key length or ivParameter is not right");
            return "";
        }
        b.b("AesCbc", "cbc decrypt param is not right");
        return "";
    }

    public static String encrypt(String str, String str2, String str3) throws UnsupportedEncodingException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str2);
            byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str3);
            if (bArrHexStr2ByteArray.length >= 16 && bArrHexStr2ByteArray2.length >= 16) {
                return encrypt(str, bArrHexStr2ByteArray, bArrHexStr2ByteArray2);
            }
            b.b("AesCbc", "key length or ivParameter length is not right");
            return "";
        }
        b.b("AesCbc", "cbc encrypt param is not right");
        return "";
    }
}
