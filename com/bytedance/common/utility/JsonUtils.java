package com.bytedance.common.utility;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class JsonUtils {
    public static void optPut(JSONObject jSONObject, String str, Object obj) throws JSONException {
        if (jSONObject != null && !StringUtils.isEmpty(str)) {
            try {
                jSONObject.put(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.JsonUtils", "optPut", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static boolean queryBoolean(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject != null && !StringUtils.isEmpty(str) && jSONObject.has(str)) {
            return jSONObject.optBoolean(str, z);
        }
        return z;
    }

    public static int queryInt(JSONObject jSONObject, String str, int i) {
        if (jSONObject != null && !StringUtils.isEmpty(str) && jSONObject.has(str)) {
            return jSONObject.optInt(str, i);
        }
        return i;
    }

    public static long queryLong(JSONObject jSONObject, String str, long j) {
        if (jSONObject != null && !StringUtils.isEmpty(str) && jSONObject.has(str)) {
            return jSONObject.optLong(str, j);
        }
        return j;
    }

    public static String queryString(JSONObject jSONObject, String str, String str2) {
        if (jSONObject != null && !StringUtils.isEmpty(str) && jSONObject.has(str)) {
            return jSONObject.optString(str, str2);
        }
        return str2;
    }
}
