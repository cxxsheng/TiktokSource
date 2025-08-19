package com.ss.android.downloadlib.utils;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public class EncryptionTools {
    public static long getBootTime() {
        return (System.currentTimeMillis() - (SystemClock.elapsedRealtimeNanos() / 1000000)) / 1000;
    }

    public static String bytesToHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    public static String encryptionAction(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bd_com.bytedance.ads.convert_");
        sb.append(str);
        sb.append("_");
        sb.append(getBootTime());
        return hash(StringBuilderCache.release(sb));
    }

    public static String hash(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return bytesToHex(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EncryptionTools", "hash", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            return str;
        }
    }
}
