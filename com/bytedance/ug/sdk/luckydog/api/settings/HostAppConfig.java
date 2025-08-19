package com.bytedance.ug.sdk.luckydog.api.settings;

import X.C152M;
import X.C154K;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class HostAppConfig {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static volatile C154K LIZJ;
    public static volatile C152M LIZLLL;
    public static volatile JSONObject LJ;
    public static volatile boolean LJFF;

    public static boolean enableGeckoPassIsBuild32() {
        return SharePrefHelper.getInstance().getPref("enable_gecko_pass_is_build_32", Boolean.TRUE);
    }

    public static boolean enableGeckoRegister() {
        return SharePrefHelper.getInstance().getPref("enable_gecko_register", Boolean.TRUE);
    }

    public static boolean getEnableShowLynxDebugBall() {
        return SharePrefHelper.getInstance().getPref("show_lynx_debug_ball", Boolean.TRUE);
    }

    public static int getLynxDebugBallHeight() {
        return SharePrefHelper.getInstance().getPref("lynx_debug_ball_height", 55);
    }

    public static String getLynxDebugBallSchema() {
        return SharePrefHelper.getInstance().getPref("lynx_debug_ball_schema", "");
    }

    public static int getLynxDebugBallWidth() {
        return SharePrefHelper.getInstance().getPref("lynx_debug_ball_width", 55);
    }

    public static String getLynxUgflowPageSchema() {
        return SharePrefHelper.getInstance().getPref("lynx_debug_ball_ugflow_page_schema", "");
    }

    public static List<String> LIZ() {
        String pref = SharePrefHelper.getInstance().getPref("route_report_params", "");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(pref);
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.optString(i) != null) {
                    arrayList.add(jSONArray.optString(i));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.HostAppConfig", "getRouteReportParams", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return arrayList;
    }
}
