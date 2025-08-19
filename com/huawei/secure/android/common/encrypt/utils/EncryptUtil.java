package com.huawei.secure.android.common.encrypt.utils;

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
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.prng.SP800SecureRandomBuilder;

/* loaded from: classes3.dex */
public class EncryptUtil {
    public static boolean c = false;
    public static boolean d = true;

    public static boolean isBouncycastleFlag() {
        return c;
    }

    public static SecureRandom genSecureRandom() {
        if (!c) {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    return SecureRandom.getInstanceStrong();
                }
                return SecureRandom.getInstance("SHA1PRNG");
            } catch (NoSuchAlgorithmException unused) {
                b.b("EncryptUtil", "genSecureRandom: NoSuchAlgorithmException");
                return null;
            }
        }
        return a();
    }

    public static SecureRandom a() {
        b.a("EncryptUtil", "generateSecureRandomNew ");
        SecureRandom secureRandom = null;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                secureRandom = SecureRandom.getInstanceStrong();
            } else {
                secureRandom = SecureRandom.getInstance("SHA1PRNG");
            }
            AESEngine aESEngine = new AESEngine();
            byte[] bArr = new byte[32];
            secureRandom.nextBytes(bArr);
            SP800SecureRandomBuilder sP800SecureRandomBuilder = new SP800SecureRandomBuilder(secureRandom, true);
            sP800SecureRandomBuilder.setEntropyBitsRequired(384);
            return sP800SecureRandomBuilder.buildCTR(aESEngine, 256, bArr, false);
        } catch (NoSuchAlgorithmException unused) {
            b.b("EncryptUtil", "NoSuchAlgorithmException");
            return secureRandom;
        } catch (Throwable th) {
            if (d) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exception : ");
                sb.append(th.getMessage());
                sb.append(" , you should implementation bcprov-jdk15on library");
                b.b("EncryptUtil", StringBuilderCache.release(sb));
                d = false;
            }
            return secureRandom;
        }
    }

    public static byte[] a(int i) {
        SecureRandom secureRandomA = a();
        if (secureRandomA == null) {
            return new byte[0];
        }
        byte[] bArr = new byte[i];
        secureRandomA.nextBytes(bArr);
        return bArr;
    }

    public static String generateSecureRandomStr(int i) {
        return HexUtil.byteArray2HexStr(generateSecureRandom(i));
    }

    public static void setBouncycastleFlag(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBouncycastleFlag: ");
        sb.append(z);
        b.c("EncryptUtil", StringBuilderCache.release(sb));
        c = z;
    }

    public static byte[] generateSecureRandom(int i) throws NoSuchAlgorithmException {
        SecureRandom secureRandom;
        if (!c) {
            byte[] bArr = new byte[i];
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    secureRandom = SecureRandom.getInstanceStrong();
                } else {
                    secureRandom = SecureRandom.getInstance("SHA1PRNG");
                }
                secureRandom.nextBytes(bArr);
                return bArr;
            } catch (NoSuchAlgorithmException unused) {
                return new byte[0];
            }
        }
        return a(i);
    }

    public static PrivateKey getPrivateKey(String str) {
        try {
            try {
                return KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str, 0)));
            } catch (GeneralSecurityException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load Key Exception:");
                sb.append(e.getMessage());
                b.b("EncryptUtil", StringBuilderCache.release(sb));
                return null;
            }
        } catch (IllegalArgumentException unused) {
            b.b("EncryptUtil", "base64 decode IllegalArgumentException");
            return null;
        } catch (Exception e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("base64 decode Exception");
            sb2.append(e2.getMessage());
            b.b("EncryptUtil", StringBuilderCache.release(sb2));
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
                b.b("EncryptUtil", StringBuilderCache.release(sb));
                return null;
            }
        } catch (IllegalArgumentException unused) {
            b.b("EncryptUtil", "base64 decode IllegalArgumentException");
            return null;
        } catch (Exception e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("base64 decode Exception");
            sb2.append(e2.getMessage());
            b.b("EncryptUtil", StringBuilderCache.release(sb2));
            return null;
        }
    }
}
