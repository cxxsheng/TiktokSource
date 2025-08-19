package com.bytedance.android.livesdk.log;

import X.C936910aNa;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class MonitorLogger {
    public JSONObject LIZ = new JSONObject();
    public JSONObject LIZIZ = new JSONObject();

    public MonitorLogger add(JSONObject jSONObject) {
        this.LIZIZ = jSONObject;
        return this;
    }

    public MonitorLogger addDuration(JSONObject jSONObject) {
        this.LIZ = jSONObject;
        return this;
    }

    public void send(String str) {
        send(str, 0);
    }

    public void send(String str, int i) {
        C936910aNa.LJIIJJI(str, i, this.LIZ, this.LIZIZ);
    }

    public MonitorLogger add(String str, Object obj) {
        try {
            this.LIZIZ.put(str, obj);
            return this;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.log.mon5", "a", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return this;
        }
    }

    public MonitorLogger addDuration(String str, float f) {
        try {
            this.LIZ.put(str, f);
            return this;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.log.mon5", "adu", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return this;
        }
    }
}
