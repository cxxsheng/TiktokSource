package com.bytedance.sdk.openadsdk.api.plugin.fo;

import O.O;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.SecureRandom;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class fo {
    public static String fo() {
        String strYv = yv(8);
        if (strYv == null || strYv.length() != 16) {
            return null;
        }
        return strYv;
    }

    public static String yv() {
        String strYv = yv(16);
        if (strYv == null || strYv.length() != 32) {
            return null;
        }
        return strYv;
    }

    public static SecureRandom z() {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                return SecureRandom.getInstanceStrong();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.api.plu.fo.fo", "z", "java/lang/Throwable", ProfileManager.VERSION);
                return new SecureRandom();
            }
        }
        return new SecureRandom();
    }

    public static String fo(String str) {
        if (!TextUtils.isEmpty(str) && str.length() >= 49) {
            String strYv = yv(str.substring(1, 33), 32);
            String strSubstring = str.substring(33, 49);
            if (strSubstring != null && strYv != null) {
                return yv.fo(str.substring(49), strSubstring, strYv);
            }
            return str;
        }
        return str;
    }

    public static String yv(String str) {
        String strYv;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strYv2 = yv();
        String strYv3 = yv(strYv2, 32);
        String strFo = fo();
        if (strYv3 != null && strFo != null) {
            strYv = yv.yv(str, strFo, strYv3);
        } else {
            strYv = null;
        }
        return O.C("3", strYv2, strFo, strYv);
    }

    public static JSONObject yv(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject2;
        }
        try {
            String strYv = yv(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            if (!TextUtils.isEmpty(strYv)) {
                jSONObject2.put("message", strYv);
                jSONObject2.put("cypher", 3);
                return jSONObject2;
            }
            jSONObject2.put("message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            jSONObject2.put("cypher", 0);
            return jSONObject2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.api.plu.fo.fo", "yv", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                jSONObject2.put("message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                jSONObject2.put("cypher", 0);
                return jSONObject2;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.sd.openadsdk.api.plu.fo.fo", "yv", "java/lang/Throwable", ProfileManager.VERSION);
                return jSONObject2;
            }
        }
    }

    public static String yv(int i) {
        try {
            byte[] bArr = new byte[i];
            z().nextBytes(bArr);
            return z.yv(bArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.fo.fo", "yv", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String yv(String str, int i) {
        if (str != null && str.length() == i) {
            int i2 = i / 2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str.substring(i2, i));
            sb.append(str.substring(0, i2));
            return StringBuilderCache.release(sb);
        }
        return null;
    }
}
