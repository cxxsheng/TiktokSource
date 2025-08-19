package com.bytedance.common.utility;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public final class StringEncryptUtils {
    public static String encryptBySHA256(String str) {
        return encrypt(str, "SHA-256");
    }

    public static String bytes2Hex(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            for (byte b : bArr) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            return sb.toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.uti1.StringEncryptUtils", "byt3hex", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static String encrypt(String str, String str2) throws NoSuchAlgorithmException {
        byte[] bytes = str.getBytes();
        try {
            if (StringUtils.isEmpty(str2)) {
                str2 = "SHA-256";
            }
            MessageDigest messageDigest = MessageDigest.getInstance(str2);
            messageDigest.update(bytes);
            return bytes2Hex(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.StringEncryptUtils", "enc1", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            return null;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.uti1.StringEncryptUtils", "enc1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
