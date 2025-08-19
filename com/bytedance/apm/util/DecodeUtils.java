package com.bytedance.apm.util;

import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public class DecodeUtils {
    public static String sKey = "";

    public static String decodeData(byte[] bArr) {
        return decodeData(bArr, "");
    }

    public static String decodeCloudData(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            str = sKey;
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return getDecodeStr(str, Base64.decode(bArr, 0));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.DecodeUtils", "decodeCloudData", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static String decodeData(byte[] bArr, String str) {
        try {
            byte[] bArrDecode = Base64.decode(bArr, 0);
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            sKey = str;
            return getDecodeStr(str, bArrDecode);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.DecodeUtils", "decd", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static String getDecodeStr(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        String str2 = "";
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
            cipher.init(2, secretKeySpec);
            String str3 = new String(cipher.doFinal(bArr));
            try {
                int iIndexOf = str3.indexOf("$");
                if (iIndexOf != -1) {
                    str3 = str3.substring(0, iIndexOf);
                    return str3;
                }
                return str3;
            } catch (Exception e) {
                e = e;
                str2 = str3;
                CatcherTrace.reportThrowable(e, "c.b.apm.uti.DecodeUtils", "getDecodeStr", "java/lang/Exception", ProfileManager.VERSION);
                return str2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
