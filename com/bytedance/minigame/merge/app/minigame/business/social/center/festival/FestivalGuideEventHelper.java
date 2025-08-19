package com.bytedance.minigame.merge.app.minigame.business.social.center.festival;

import X.C0IZ9;
import X.C473260IaP;
import X.C485620IuL;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class FestivalGuideEventHelper {
    public static void mpAwemeLoginEvent(Boolean bool, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_param_for_special", "micro_game").put("mp_id", str).put("login_reason", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.cen.fes.fes1", "mpawloge", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C485620IuL.LJII("mp_aweme_login", jSONObject);
    }

    public static void mpAwemeLoginResultEvent(Boolean bool, String str, String str2, Boolean bool2) throws JSONException {
        String str3;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObjectPut = jSONObject.put("_param_for_special", "micro_game").put("mp_id", str).put("login_reason", str2);
            if (bool2.booleanValue()) {
                str3 = "success";
            } else {
                str3 = "failed";
            }
            jSONObjectPut.put("result", str3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.cen.fes.fes1", "mpawlogrese", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C485620IuL.LJII("mp_aweme_login_result", jSONObject);
    }

    public static void mpFloatClickEvent(Boolean bool, IAppInfo iAppInfo, String str, String str2, String str3, String str4) {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_float_click", null, iAppInfo.getSchemeInfo(), null);
        c473260IaPLIZ.LIZ.kv("_param_for_special", "micro_game");
        c473260IaPLIZ.LIZ.kv("mp_id", iAppInfo.getAppId());
        c473260IaPLIZ.LIZ.kv("mp_name", iAppInfo.getAppName());
        c473260IaPLIZ.LIZ.kv("target_type", str);
        c473260IaPLIZ.LIZ.kv("target_id", str2);
        c473260IaPLIZ.LIZ.kv("float_type", str3);
        c473260IaPLIZ.LIZ.kv("icon_url", str4);
        c473260IaPLIZ.LIZ();
    }

    public static void mpFloatCloseEvent(Boolean bool, IAppInfo iAppInfo, String str, String str2, String str3, String str4) {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_float_close", null, iAppInfo.getSchemeInfo(), null);
        c473260IaPLIZ.LIZ.kv("_param_for_special", "micro_game");
        c473260IaPLIZ.LIZ.kv("mp_id", iAppInfo.getAppId());
        c473260IaPLIZ.LIZ.kv("mp_name", iAppInfo.getAppName());
        c473260IaPLIZ.LIZ.kv("target_type", str);
        c473260IaPLIZ.LIZ.kv("target_id", str2);
        c473260IaPLIZ.LIZ.kv("float_type", str3);
        c473260IaPLIZ.LIZ.kv("icon_url", str4);
        c473260IaPLIZ.LIZ();
    }

    public static void mpFloatShowEvent(Boolean bool, IAppInfo iAppInfo, String str, String str2, String str3, String str4) {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_float_show", null, iAppInfo.getSchemeInfo(), null);
        c473260IaPLIZ.LIZ.kv("_param_for_special", "micro_game");
        c473260IaPLIZ.LIZ.kv("mp_id", iAppInfo.getAppId());
        c473260IaPLIZ.LIZ.kv("mp_name", iAppInfo.getAppName());
        c473260IaPLIZ.LIZ.kv("target_type", str);
        c473260IaPLIZ.LIZ.kv("target_id", str2);
        c473260IaPLIZ.LIZ.kv("float_type", str3);
        c473260IaPLIZ.LIZ.kv("icon_url", str4);
        c473260IaPLIZ.LIZ();
    }

    public static void mpClickEvent(Boolean bool, String str, String str2, String str3, String str4, String str5, String str6) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_param_for_special", "micro_game").put("mp_id", str).put("launch_from", str2).put("location", str3).put(Scene.SCENE_SERVICE, str4).put("rely_mp_id", str5).put("rely_mp_name", str6);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.cen.fes.fes1", "mpcle", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C485620IuL.LJII("mp_click", jSONObject);
    }

    public static void mpShowEvent(Boolean bool, String str, String str2, String str3, String str4, String str5, String str6) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_param_for_special", "micro_game").put("mp_id", str).put("launch_from", str2).put("location", str3).put(Scene.SCENE_SERVICE, str4).put("rely_mp_id", str5).put("rely_mp_name", str6);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.cen.fes.fes1", "mpse", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C485620IuL.LJII("mp_show", jSONObject);
    }
}
