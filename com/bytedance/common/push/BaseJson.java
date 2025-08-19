package com.bytedance.common.push;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BaseJson {
    public void add(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                jSONObject.put(next, jSONObject2.get(next));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.pus.BaseJson", "a", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public void add(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pus.BaseJson", "a", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void add(JSONObject jSONObject, String str, JSONArray jSONArray) throws JSONException {
        try {
            jSONObject.put(str, jSONArray);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pus.BaseJson", "a", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void add(JSONObject jSONObject, String str, JSONObject jSONObject2) throws JSONException {
        try {
            jSONObject.put(str, jSONObject2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pus.BaseJson", "a", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void add(JSONObject jSONObject, String str, float f) throws JSONException {
        try {
            jSONObject.put(str, f);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pus.BaseJson", "a", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void add(JSONObject jSONObject, String str, boolean z) throws JSONException {
        try {
            jSONObject.put(str, z);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pus.BaseJson", "a", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void add(JSONObject jSONObject, String str, double d) throws JSONException {
        try {
            jSONObject.put(str, d);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pus.BaseJson", "a", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void add(JSONObject jSONObject, String str, long j) throws JSONException {
        try {
            jSONObject.put(str, j);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pus.BaseJson", "a", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
