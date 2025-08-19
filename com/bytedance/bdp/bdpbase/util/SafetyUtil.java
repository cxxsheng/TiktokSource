package com.bytedance.bdp.bdpbase.util;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes35.dex */
public class SafetyUtil {
    public static String genRandomString() {
        return RandomString(16);
    }

    public static String RandomString(int i) {
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < i; i2++) {
            stringBuffer.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
        }
        return stringBuffer.toString();
    }

    public static TTCode generateTTCode(Context context) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        TTCode tTCode = new TTCode();
        tTCode.i = genRandomString();
        tTCode.v = genRandomString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tTCode.i);
        sb.append("#");
        sb.append(tTCode.v);
        String strRelease = StringBuilderCache.release(sb);
        int i = 2;
        do {
            byte[] bArrEncryptContent = RSAUtil.encryptContent(context, strRelease);
            if (bArrEncryptContent != null && bArrEncryptContent.length > 0) {
                tTCode.code = Base64.encodeToString(bArrEncryptContent, 2);
            }
            if (!TextUtils.isEmpty(tTCode.code)) {
                break;
            }
            i--;
        } while (i >= 0);
        return tTCode;
    }

    public static byte[] encryptHmacSHA1(String str, String str2) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(StandardCharsets.UTF_8), "HmacSHA1");
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec);
            return mac.doFinal(str2.getBytes(StandardCharsets.UTF_8));
        } catch (InvalidKeyException | NoSuchAlgorithmException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.saf4", "enc1hmsha1", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            return null;
        }
    }

    public static String AESDecrypt(String str, String str2, String str3) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(str2.getBytes(StandardCharsets.UTF_8));
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(StandardCharsets.UTF_8), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return StringUtils.newString(cipher.doFinal(Base64.decode(str3, 0)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.saf4", "aesdec1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String AESEncrypt(String str, String str2, String str3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(str2.getBytes(StandardCharsets.UTF_8));
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(StandardCharsets.UTF_8), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return Base64.encodeToString(cipher.doFinal(str3.getBytes()), 2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.saf4", "aesenc1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
