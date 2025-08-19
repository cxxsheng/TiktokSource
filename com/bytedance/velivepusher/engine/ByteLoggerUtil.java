package com.bytedance.velivepusher.engine;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ByteLoggerUtil {
    public static void onEventJSON(JSONObject jSONObject) {
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("livesdk_live_client_applog_monitor_log", jSONObject, "com.bytedance.velivepusher.engine.ByteLoggerUtil", "com.bytedance.velivepusher.engine.ByteLoggerUtil", "onEventJSON", "(Lorg/json/JSONObject;)V", ProfileManager.VERSION);
    }

    public static void onEventString(String str) {
        try {
            onEventJSON(new JSONObject(str));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.velivepusher.eng.ByteLoggerUtil", "onEventString", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
