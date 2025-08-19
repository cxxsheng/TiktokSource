package org.android.agoo.common;

import com.bytedance.memoryx.StringBuilderCache;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public final class a {
    public static final ThreadLocal<Cipher> a = new ThreadLocal<>();

    public static Cipher a() throws NoSuchPaddingException, NoSuchAlgorithmException {
        ThreadLocal<Cipher> threadLocal = a;
        Cipher cipher = threadLocal.get();
        if (cipher == null) {
            try {
                cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                threadLocal.set(cipher);
            } catch (NoSuchAlgorithmException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get Chipher error:");
                sb.append(e.getMessage());
                throw new RuntimeException(StringBuilderCache.release(sb), e);
            } catch (NoSuchPaddingException e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get Chipher error:");
                sb2.append(e2.getMessage());
                throw new RuntimeException(StringBuilderCache.release(sb2), e2);
            }
        }
        return cipher;
    }

    public static byte[] a(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Throwable th) {
            throw new RuntimeException("md5 value Throwable", th);
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "HmacSHA1");
        try {
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec);
            return mac.doFinal(bArr2);
        } catch (Throwable th) {
            throw new RuntimeException("HmacSHA1 Throwable", th);
        }
    }

    public static byte[] a(byte[] bArr, SecretKeySpec secretKeySpec, byte[] bArr2) {
        try {
            return a(secretKeySpec, bArr2, 2).doFinal(bArr);
        } catch (BadPaddingException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AES decrypt error:");
            sb.append(e.getMessage());
            throw new IllegalArgumentException(StringBuilderCache.release(sb), e);
        } catch (IllegalBlockSizeException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AES decrypt error:");
            sb2.append(e2.getMessage());
            throw new IllegalArgumentException(StringBuilderCache.release(sb2), e2);
        }
    }

    public static Cipher a(SecretKeySpec secretKeySpec, byte[] bArr, int i) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipherA = a();
        try {
            cipherA.init(i, secretKeySpec, new IvParameterSpec(bArr));
            return cipherA;
        } catch (IllegalArgumentException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init Chipher error:");
            sb.append(e.getMessage());
            throw new RuntimeException(StringBuilderCache.release(sb), e);
        } catch (InvalidAlgorithmParameterException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init Chipher error:");
            sb2.append(e2.getMessage());
            throw new RuntimeException(StringBuilderCache.release(sb2), e2);
        } catch (InvalidKeyException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("init Chipher error:");
            sb3.append(e3.getMessage());
            throw new RuntimeException(StringBuilderCache.release(sb3), e3);
        }
    }
}
