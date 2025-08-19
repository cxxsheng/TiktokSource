package com.tt.miniapp.suffixmeta;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SuffixMetaMonitor {
    public static void requestSuffixMetaFail(BdpAppContext bdpAppContext, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorMsg", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.suf.suf2", "resufmet1fa", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("SuffixMetaMonitor", e);
        }
        monitor(bdpAppContext, 1000, jSONObject);
    }

    public static void monitor(BdpAppContext bdpAppContext, int i, JSONObject jSONObject) {
        try {
            AppBrandMonitor.statusRate(bdpAppContext, null, null, "mp_suffix_meta", i, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.suf.suf2", "mo", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("SuffixMetaMonitor", e);
        }
    }

    public static void removeCachePropertyFail(BdpAppContext bdpAppContext, String str, List<String> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorMsg", str);
            jSONObject.put("propertyName", list);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.suf.suf2", "remcapro1fa", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("SuffixMetaMonitor", e);
        }
        monitor(bdpAppContext, 1002, jSONObject);
    }

    public static void saveSuffixMetaFail(BdpAppContext bdpAppContext, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorMsg", str);
            jSONObject.put("originData", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.suf.suf2", "sasufmet1fa", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("SuffixMetaMonitor", e);
        }
        monitor(bdpAppContext, 1001, jSONObject);
    }
}
