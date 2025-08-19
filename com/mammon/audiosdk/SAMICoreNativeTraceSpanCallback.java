package com.mammon.audiosdk;

import com.GlobalProxyLancet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class SAMICoreNativeTraceSpanCallback {
    public static SAMICoreTraceSpanCallback userCallback;

    public static void setTraceSpanCallback(SAMICoreTraceSpanCallback sAMICoreTraceSpanCallback) {
        userCallback = sAMICoreTraceSpanCallback;
    }

    public static void onSpan(int i, String str, String str2, String str3, String str4, String str5) {
        JSONObject jSONObject;
        if (userCallback != null) {
            if (str5 != null) {
                try {
                    jSONObject = new JSONObject(str5);
                } catch (JSONException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    jSONObject = new JSONObject();
                }
            } else {
                jSONObject = null;
            }
            userCallback.onSpan(i, str, str2, str3, str4, jSONObject);
        }
    }
}
