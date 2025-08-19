package com.bytedance.bdlocation.utils;

import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class EncryptUtil {
    public static String decrypt(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                byte[] bArrDecode = Base64.decode(str, 10);
                int length = bArrDecode.length;
                for (int i = 0; i < length; i++) {
                    bArrDecode[i] = (byte) (bArrDecode[i] ^ (-99));
                }
                return new String(bArrDecode);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.ut.EncryptUtil", "dec1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static String encrypt(JSONObject jSONObject) throws UnsupportedEncodingException {
        if (jSONObject == null) {
            return null;
        }
        try {
            byte[] bytes = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("utf-8");
            int length = bytes.length;
            for (int i = 0; i < length; i++) {
                bytes[i] = (byte) (bytes[i] ^ (-99));
            }
            return Base64.encodeToString(bytes, 10);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.ut.EncryptUtil", "enc1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
