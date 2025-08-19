package com.huawei.secure.android.common.util;

import android.os.Build;
import android.util.Base64;
import com.bytedance.memoryx.StringBuilderCache;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/* loaded from: classes3.dex */
public class EncryptUtil {
    public static String generateSecureRandomStr(int i) {
        return HexUtil.byteArray2HexStr(generateSecureRandom(i));
    }

    public static PrivateKey getPrivateKey(String str) {
        try {
            try {
                return KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str, 0)));
            } catch (GeneralSecurityException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load Key Exception:");
                sb.append(e.getMessage());
                LogsUtil.e("EncryptUtil", StringBuilderCache.release(sb), true);
                return null;
            }
        } catch (IllegalArgumentException unused) {
            LogsUtil.e("EncryptUtil", "base64 decode IllegalArgumentException", true);
            return null;
        } catch (Exception unused2) {
            LogsUtil.e("EncryptUtil", "base64 decode Exception", true);
            return null;
        }
    }

    public static RSAPublicKey getPublicKey(String str) {
        try {
            try {
                return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
            } catch (GeneralSecurityException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load Key Exception:");
                sb.append(e.getMessage());
                LogsUtil.e("EncryptUtil", StringBuilderCache.release(sb), true);
                return null;
            }
        } catch (IllegalArgumentException unused) {
            LogsUtil.e("EncryptUtil", "base64 decode IllegalArgumentException", true);
            return null;
        } catch (Exception unused2) {
            LogsUtil.e("EncryptUtil", "base64 decode Exception", true);
            return null;
        }
    }

    public static byte[] generateSecureRandom(int i) throws NoSuchAlgorithmException {
        SecureRandom secureRandom;
        byte[] bArr = new byte[i];
        try {
        } catch (NoSuchAlgorithmException unused) {
            LogsUtil.e("EncryptUtil", "getSecureRandomBytes: NoSuchAlgorithmException");
        }
        if (Build.VERSION.SDK_INT >= 26) {
            secureRandom = SecureRandom.getInstanceStrong();
        } else {
            secureRandom = null;
        }
        if (secureRandom == null) {
            try {
                secureRandom = SecureRandom.getInstance("SHA1PRNG");
            } catch (NoSuchAlgorithmException unused2) {
                LogsUtil.e("EncryptUtil", "getSecureRandomBytes getInstance: NoSuchAlgorithmException");
                return new byte[0];
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getSecureRandomBytes getInstance: exception : ");
                sb.append(e.getMessage());
                LogsUtil.e("EncryptUtil", StringBuilderCache.release(sb));
                return new byte[0];
            }
        }
        secureRandom.nextBytes(bArr);
        return bArr;
    }
}
