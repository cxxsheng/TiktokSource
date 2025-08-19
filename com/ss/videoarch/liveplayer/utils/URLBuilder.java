package com.ss.videoarch.liveplayer.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.ss.videoarch.liveplayer.u;
import com.ss.videoarch.liveplayer.z;
import java.net.URL;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class URLBuilder {
    public static final URL build(String str) {
        try {
            return new URL(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.ut.URLBuilder", "bu", "java/lang/Exception", ProfileManager.VERSION);
            MyLog.d("URLBuilder", e.toString());
            return null;
        }
    }

    public static JSONObject buildStreamDataJson(z zVar, u uVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            new JSONObject();
            new ArrayList();
            new ArrayList();
            throw null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.ut.URLBuilder", "buildStreamDataJson", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
