package com.huawei.secure.android.common.encrypt.aes;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public class CipherUtil {
    public static Cipher getAesCbcEncryptCipher(byte[] bArr) {
        return getAesCbcEncryptCipher(bArr, EncryptUtil.generateSecureRandom(16));
    }

    public static Cipher getAesGcmEncryptCipher(byte[] bArr) throws NoSuchAlgorithmException {
        byte[] bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(12);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getEncryptCipher: iv is : ");
        sb.append(HexUtil.byteArray2HexStr(bArrGenerateSecureRandom));
        b.a("CipherUtil", StringBuilderCache.release(sb));
        return getAesGcmEncryptCipher(bArr, bArrGenerateSecureRandom);
    }

    public static Cipher getAesCbcDecryptCipher(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, 2);
    }

    public static Cipher getAesCbcEncryptCipher(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, 1);
    }

    public static Cipher getAesGcmDecryptCipher(byte[] bArr, byte[] bArr2) {
        return b(bArr, bArr2, 2);
    }

    public static Cipher getAesGcmEncryptCipher(byte[] bArr, byte[] bArr2) {
        return b(bArr, bArr2, 1);
    }

    public static int a(Cipher cipher, byte[] bArr) {
        if (cipher != null && bArr != null) {
            return cipher.getOutputSize(bArr.length);
        }
        return -1;
    }

    public static Cipher getAesCbcDecryptCipher(byte[] bArr, Cipher cipher) {
        return getAesCbcDecryptCipher(bArr, cipher.getIV());
    }

    public static Cipher getAesGcmDecryptCipher(byte[] bArr, Cipher cipher) {
        return getAesGcmDecryptCipher(bArr, cipher.getIV());
    }

    public static int getAesCbcEncryptContentLen(byte[] bArr, byte[] bArr2) {
        return getAesCbcEncryptContentLen(bArr, bArr2, EncryptUtil.generateSecureRandom(16));
    }

    public static int getAesGcmEncryptContentLen(byte[] bArr, byte[] bArr2) {
        return getAesGcmEncryptContentLen(bArr, bArr2, EncryptUtil.generateSecureRandom(12));
    }

    public static byte[] getContent(Cipher cipher, byte[] bArr) {
        if (cipher != null && bArr != null) {
            try {
                return cipher.doFinal(bArr, 0, bArr.length);
            } catch (BadPaddingException unused) {
                b.b("CipherUtil", "getContent: BadPaddingException");
                return new byte[0];
            } catch (IllegalBlockSizeException unused2) {
                b.b("CipherUtil", "getContent: IllegalBlockSizeException");
                return new byte[0];
            }
        }
        b.b("CipherUtil", "getEncryptCOntent: cipher is null or content is null");
        return new byte[0];
    }

    public static Cipher a(byte[] bArr, byte[] bArr2, int i) {
        return a(bArr, bArr2, i, "AES/CBC/PKCS5Padding");
    }

    public static Cipher b(byte[] bArr, byte[] bArr2, int i) {
        return a(bArr, bArr2, i, "AES/GCM/NoPadding");
    }

    public static int getAesCbcEncryptContentLen(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return a(getAesCbcEncryptCipher(bArr2, bArr3), bArr);
    }

    public static int getAesGcmEncryptContentLen(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return a(getAesGcmEncryptCipher(bArr2, bArr3), bArr);
    }

    public static int getContent(Cipher cipher, byte[] bArr, byte[] bArr2) {
        if (cipher != null && bArr != null) {
            try {
                return cipher.doFinal(bArr, 0, bArr.length, bArr2);
            } catch (BadPaddingException unused) {
                b.b("CipherUtil", "getContent: BadPaddingException");
                return -1;
            } catch (IllegalBlockSizeException unused2) {
                b.b("CipherUtil", "getContent: IllegalBlockSizeException");
                return -1;
            } catch (ShortBufferException unused3) {
                b.b("CipherUtil", "getContent: ShortBufferException");
                return -1;
            }
        }
        b.b("CipherUtil", "getEncryptCOntent: cipher is null or content is null");
        return -1;
    }

    public static Cipher a(byte[] bArr, byte[] bArr2, int i, String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec ivParameterSpec;
        if (bArr != null && bArr.length >= 16 && bArr2 != null && bArr2.length >= 12 && AesGcm.isBuildVersionHigherThan19()) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                Cipher cipher = Cipher.getInstance(str);
                if ("AES/GCM/NoPadding".equals(str)) {
                    ivParameterSpec = AesGcm.getGcmAlgorithmParams(bArr2);
                } else {
                    ivParameterSpec = new IvParameterSpec(bArr2);
                }
                cipher.init(i, secretKeySpec, ivParameterSpec);
                return cipher;
            } catch (GeneralSecurityException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GCM encrypt data error");
                sb.append(e.getMessage());
                b.b("CipherUtil", StringBuilderCache.release(sb));
                return null;
            }
        }
        b.b("CipherUtil", "gcm encrypt param is not right");
        return null;
    }

    public static int getContent(Cipher cipher, byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        if (cipher != null && bArr != null) {
            return cipher.doFinal(bArr, i, i2, bArr2, i3);
        }
        b.b("CipherUtil", "getEncryptCOntent: cipher is null or content is null");
        return -1;
    }
}
