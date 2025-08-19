package com.heytap.msp.push.encrypt;

import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.utils.d;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public class AESEncrypt {
    public static String decrypt(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String[] strArrSplit = str2.split("%IV1%");
        byte[] bArrB = a.b(strArrSplit[0]);
        byte[] bArrB2 = a.b(strArrSplit[1]);
        SecretKeySpec secretKeySpec = new SecretKeySpec(a.b(str), "AES");
        Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(bArrB2));
        return new String(cipher.doFinal(bArrB));
    }

    public static String encrypt(String str) {
        try {
            return encrypt("isvrbeT7qUywVEZ1Ia0/aUVA/TcFaeV0wC8qFLc8rg4=", str);
        } catch (Exception e) {
            d.b(e.getLocalizedMessage());
            return "";
        }
    }

    public static String encrypt(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(a.b(str), "AES");
        Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
        cipher.init(1, secretKeySpec);
        String strD = a.d(cipher.getIV());
        String strD2 = a.d(cipher.doFinal(str2.getBytes()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strD2);
        sb.append("%IV1%");
        sb.append(strD);
        return StringBuilderCache.release(sb);
    }

    public static String genKey() throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(256);
        return a.d(keyGenerator.generateKey().getEncoded());
    }
}
