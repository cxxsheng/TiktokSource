package com.ss.android.ugc.aweme.net.lancet;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class WebLancet {
    public static void reportMonitor(String str) throws JSONException {
        try {
            Uri uri = Uri.parse(str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str);
            jSONObject.put("host", uri.getHost());
            MonitorUtils.monitorCommonLog("webview_geolocation_log", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.la.web77", "rmo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
