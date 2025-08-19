package com.huawei.secure.android.common.encrypt.rsa;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes3.dex */
public abstract class RSAEncrypt {
    public static boolean isPrivateKeyLengthRight(RSAPrivateKey rSAPrivateKey) {
        if (rSAPrivateKey == null || rSAPrivateKey.getModulus().bitLength() < 2048) {
            return false;
        }
        return true;
    }

    public static boolean isPublicKeyLengthRight(RSAPublicKey rSAPublicKey) {
        if (rSAPublicKey == null || rSAPublicKey.getModulus().bitLength() < 2048) {
            return false;
        }
        return true;
    }

    public static Map<String, Key> generateRSAKeyPair(int i) throws NoSuchAlgorithmException {
        HashMap map = new HashMap(2);
        if (i < 2048) {
            b.b("RSAEncrypt", "generateRSAKeyPair: key length is too short");
            return map;
        }
        SecureRandom secureRandomGenSecureRandom = EncryptUtil.genSecureRandom();
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(i, secureRandomGenSecureRandom);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
        map.put("publicKey", publicKey);
        map.put("privateKey", privateKey);
        return map;
    }

    public static String decrypt(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return decrypt(str, EncryptUtil.getPrivateKey(str2));
        }
        b.b("RSAEncrypt", "content or private key is null");
        return "";
    }

    public static String encrypt(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return encrypt(str, EncryptUtil.getPublicKey(str2));
        }
        b.b("RSAEncrypt", "content or public key is null");
        return "";
    }

    public static byte[] decrypt(byte[] bArr, PrivateKey privateKey) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArrDoFinal = new byte[0];
        if (bArr != null && privateKey != null && isPrivateKeyLengthRight((RSAPrivateKey) privateKey)) {
            try {
                Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
                cipher.init(2, privateKey);
                bArrDoFinal = cipher.doFinal(bArr);
                return bArrDoFinal;
            } catch (GeneralSecurityException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RSA decrypt exception : ");
                sb.append(e.getMessage());
                b.b("RSAEncrypt", StringBuilderCache.release(sb));
                return bArrDoFinal;
            }
        }
        b.b("RSAEncrypt", "content or privateKey is null , or length is too short");
        return bArrDoFinal;
    }

    public static byte[] encrypt(byte[] bArr, PublicKey publicKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArr2 = new byte[0];
        if (bArr != null && publicKey != null && isPublicKeyLengthRight((RSAPublicKey) publicKey)) {
            try {
                Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
                cipher.init(1, publicKey);
                return cipher.doFinal(bArr);
            } catch (GeneralSecurityException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RSA encrypt exception : ");
                sb.append(e.getMessage());
                b.b("RSAEncrypt", StringBuilderCache.release(sb));
                return bArr2;
            }
        }
        b.b("RSAEncrypt", "content or PublicKey is null , or length is too short");
        return bArr2;
    }

    public static String decrypt(String str, PrivateKey privateKey) {
        if (!TextUtils.isEmpty(str) && privateKey != null && isPrivateKeyLengthRight((RSAPrivateKey) privateKey)) {
            try {
                return new String(decrypt(Base64.decode(str, 0), privateKey), "UTF-8");
            } catch (UnsupportedEncodingException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RSA decrypt exception : ");
                sb.append(e.getMessage());
                b.b("RSAEncrypt", StringBuilderCache.release(sb));
                return "";
            } catch (Exception e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("exception : ");
                sb2.append(e2.getMessage());
                b.b("RSAEncrypt", StringBuilderCache.release(sb2));
                return "";
            }
        }
        b.b("RSAEncrypt", "content or privateKey is null , or length is too short");
        return "";
    }

    public static String encrypt(String str, PublicKey publicKey) {
        if (!TextUtils.isEmpty(str) && publicKey != null && isPublicKeyLengthRight((RSAPublicKey) publicKey)) {
            try {
                return Base64.encodeToString(encrypt(str.getBytes("UTF-8"), publicKey), 0);
            } catch (UnsupportedEncodingException unused) {
                b.b("RSAEncrypt", "encrypt: UnsupportedEncodingException");
                return "";
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exception : ");
                sb.append(e.getMessage());
                b.b("RSAEncrypt", StringBuilderCache.release(sb));
                return "";
            }
        }
        b.b("RSAEncrypt", "content or PublicKey is null , or length is too short");
        return "";
    }
}
