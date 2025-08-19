package com.ixigua.utility;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class JsonUtil {
    public static JSONObject buildJsonObject(String... strArr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (strArr != null) {
            try {
                if (strArr.length > 0 && strArr.length % 2 == 0) {
                    for (int i = 0; i < strArr.length; i += 2) {
                        jSONObject.put(strArr[i], strArr[i + 1]);
                    }
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    public static JSONObject buildJsonObject(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, str2);
            return jSONObject;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject mergeJsonObject(org.json.JSONObject r3, org.json.JSONObject r4) throws org.json.JSONException {
        /*
            if (r3 != 0) goto L7
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
        L7:
            if (r4 == 0) goto L11
            int r0 = r4.length()     // Catch: java.lang.Exception -> L2c
            if (r0 <= 0) goto L11
            r0 = 0
            goto L12
        L11:
            r0 = 1
        L12:
            if (r0 != 0) goto L30
            java.util.Iterator r2 = r4.keys()     // Catch: java.lang.Exception -> L2c
        L18:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L2c
            if (r0 == 0) goto L30
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Exception -> L2c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L2c
            java.lang.Object r0 = r4.get(r1)     // Catch: java.lang.Exception -> L2c
            r3.put(r1, r0)     // Catch: java.lang.Exception -> L2c
            goto L18
        L2c:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L30:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.utility.JsonUtil.mergeJsonObject(org.json.JSONObject, org.json.JSONObject):org.json.JSONObject");
    }

    public static JSONObject appendJsonObject(JSONObject jSONObject, String... strArr) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (strArr != null) {
            try {
                if (strArr.length > 0 && strArr.length % 2 == 0) {
                    for (int i = 0; i < strArr.length; i += 2) {
                        jSONObject.put(strArr[i], strArr[i + 1]);
                    }
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    public static JSONObject appendJsonObject(JSONObject jSONObject, String str, JSONObject jSONObject2) throws JSONException {
        boolean z;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                if (jSONObject2 != null && jSONObject2.length() > 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    jSONObject.put(str, jSONObject2);
                    return jSONObject;
                }
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }
}
