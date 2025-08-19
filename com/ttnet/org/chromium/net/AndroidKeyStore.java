package com.ttnet.org.chromium.net;

import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.Log;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes3.dex */
public class AndroidKeyStore {
    public static String getPrivateKeyClassName(PrivateKey privateKey) {
        return privateKey.getClass().getName();
    }

    public static boolean privateKeySupportsCipher(PrivateKey privateKey, String str) throws InvalidKeyException {
        try {
            Cipher.getInstance(str).init(1, privateKey);
            return true;
        } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException unused) {
            return false;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Exception while checking support for ");
            sb.append(str);
            sb.append(": ");
            sb.append(e);
            Log.e("AndroidKeyStore", StringBuilderCache.release(sb), new Object[0]);
            return false;
        }
    }

    public static boolean privateKeySupportsSignature(PrivateKey privateKey, String str) throws InvalidKeyException {
        try {
            Signature.getInstance(str).initSign(privateKey);
            return true;
        } catch (InvalidKeyException | NoSuchAlgorithmException unused) {
            return false;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Exception while checking support for ");
            sb.append(str);
            sb.append(": ");
            sb.append(e);
            Log.e("AndroidKeyStore", StringBuilderCache.release(sb), new Object[0]);
            return false;
        }
    }

    public static byte[] encryptWithPrivateKey(PrivateKey privateKey, String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            Cipher cipher = Cipher.getInstance(str);
            try {
                cipher.init(1, privateKey);
                return cipher.doFinal(bArr);
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Exception while encrypting input with ");
                sb.append(str);
                sb.append(" and ");
                sb.append(privateKey.getAlgorithm());
                sb.append(" private key (");
                sb.append(privateKey.getClass().getName());
                sb.append("): ");
                sb.append(e);
                Log.e("AndroidKeyStore", StringBuilderCache.release(sb), new Object[0]);
                return null;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Cipher ");
            sb2.append(str);
            sb2.append(" not supported: ");
            sb2.append(e2);
            Log.e("AndroidKeyStore", StringBuilderCache.release(sb2), new Object[0]);
            return null;
        }
    }

    public static byte[] signWithPrivateKey(PrivateKey privateKey, String str, byte[] bArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        try {
            Signature signature = Signature.getInstance(str);
            try {
                signature.initSign(privateKey);
                signature.update(bArr);
                return signature.sign();
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Exception while signing message with ");
                sb.append(str);
                sb.append(" and ");
                sb.append(privateKey.getAlgorithm());
                sb.append(" private key (");
                sb.append(privateKey.getClass().getName());
                sb.append("): ");
                sb.append(e);
                Log.e("AndroidKeyStore", StringBuilderCache.release(sb), new Object[0]);
                return null;
            }
        } catch (NoSuchAlgorithmException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Signature algorithm ");
            sb2.append(str);
            sb2.append(" not supported: ");
            sb2.append(e2);
            Log.e("AndroidKeyStore", StringBuilderCache.release(sb2), new Object[0]);
            return null;
        }
    }
}
