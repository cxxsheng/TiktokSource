package com.bytedance.ug.sdk.luckydog.api.util;

import X.C204938150z;
import android.text.Html;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.window.LuckyDialogConstants;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class LuckyDogEventHelper {
    public static void onSDKEnabledEvent(boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_enabled", z);
            LuckyDogAppLog.onAppLogEvent("luckydog_app_settings", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "onSDKEnabledEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onTabPrepareShowEvent(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tab_id", j);
            LuckyDogAppLog.onAppLogEvent("luckydog_tab_prepare_show", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "onTabPrepareShowEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void sendLuckyDogPluginLoadedEvent(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("aar_name", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "sendLuckyDogPluginLoadedEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LuckyDogAppLog.onAppLogEvent("luckydog_plugin_aar_loaded", jSONObject);
    }

    public static String LIZ(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            return Html.fromHtml(str).toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "convertFromHtml", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public static void sendTabDismissEvent(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tab_id", String.valueOf(j)).put("time", String.valueOf(TimeManager.inst().getCurrentTimeStamp()));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "sendTabDismissEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LuckyDogAppLog.onAppLogEvent("luckydog_tab_dismiss", jSONObject);
    }

    public static void onTabClickEvent(Map<String, Object> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    if (!TextUtils.isEmpty(str) && map.get(str) != null) {
                        jSONObject.put(str, map.get(str));
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "onTabClickEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        LuckyDogAppLog.onAppLogEvent("luckydog_tab_click", jSONObject);
        jSONObject.put("page_type", "feed");
        LuckyDogAppLog.onAppLogEvent("sdk_ug_resource_click", jSONObject);
    }

    public static void onTabShowEvent(Map<String, Object> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    if (!TextUtils.isEmpty(str) && map.get(str) != null) {
                        jSONObject.put(str, map.get(str));
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "onTabShowEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        LuckyDogAppLog.onAppLogEvent("luckydog_tab_show", jSONObject);
        jSONObject.put("page_type", "feed");
        LuckyDogAppLog.onAppLogEvent("sdk_ug_resource_show", jSONObject);
    }

    public static void onConsumeTimeEvent(String str, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("function_name", str).put("duration_ms", j);
            LuckyDogAppLog.onAppLogEvent("luckydog_consume_time", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "onConsumeTimeEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onFetchGeckoEvent(boolean z, String str) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        try {
            jSONObject.put("success", i).put("url_msg", str);
            LuckyDogAppLog.onAppLogEvent("luckydog_gecko_fetch", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "onFetchGeckoEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onTabFailEvent(long j, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tab_id", j).put("fail_msg", str).put("time", String.valueOf(TimeManager.inst().getCurrentTimeStamp()));
            LuckyDogAppLog.onAppLogEvent("luckydog_tab_fail", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "onTabFailEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void sendLottieDismissEvent(long j, long j2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("lottie_id", String.valueOf(j)).put("time", String.valueOf(j2));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "sendLottieDismissEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LuckyDogAppLog.onAppLogEvent("luckydog_lottie_dismiss", jSONObject);
    }

    public static void sendTipsDismissEvent(long j, long j2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tip_id", String.valueOf(j)).put("time", String.valueOf(j2));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "sendTipsDismissEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LuckyDogAppLog.onAppLogEvent("luckydog_tip_dismiss", jSONObject);
    }

    public static void sendTipsShowEvent(long j, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tip_id", String.valueOf(j)).put("result", str).put("time", String.valueOf(TimeManager.inst().getCurrentTimeStamp()));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "sendTipsShowEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LuckyDogAppLog.onAppLogEvent("luckydog_tip_show", jSONObject);
    }

    public static void onAckActionEvent(boolean z, int i, String str) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        try {
            jSONObject.put("success", i2).put("err_no", i).put("msg", str);
            LuckyDogAppLog.onAppLogEvent("luckydog_upload_ack_action", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "onAckActionEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onCheckActionEvent(boolean z, int i, String str) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        try {
            jSONObject.put("success", i2).put("err_no", i).put("msg", str);
            LuckyDogAppLog.onAppLogEvent("luckydog_upload_has_action", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "onCheckActionEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void sendLottieShowEvent(long j, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("lottie_id", String.valueOf(j)).put("result", str).put("error", str2).put("time", String.valueOf(TimeManager.inst().getCurrentTimeStamp()));
            LuckyDogAppLog.onAppLogEvent("luckydog_lottie_show", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "sendLottieShowEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJFF(int i, long j, long j2, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("channel", i).put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str).put("old_version", (int) j).put("new_version", (int) j2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "sendSettingsProbeEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LuckyDogAppLog.onAppLogEvent("luckydog_settings_probe_update", jSONObject);
    }

    public static void popupRemoveBeforeEnqueueEvent(long j, String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pop_id", j).put("pop_name", LIZ(str)).put("pop_key", str2).put(MiPushCommandMessage.KEY_REASON, str3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "popupRemoveBeforeEnqueueEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LuckyDogAppLog.onAppLogEvent("popup_remove_before_enqueue", jSONObject);
    }

    public static void onInstallEvent(boolean z, int i, String str, String str2) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        try {
            jSONObject.put("success", i2).put("error_code", i);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("error_msg", str);
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("exception_class", str2);
            }
            LuckyDogAppLog.onAppLogEvent("luckydog_upload_install", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "onInstallEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJ(String str, String str2, String str3, String str4, String str5) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status_type", str);
            jSONObject.put("msg", str2);
            jSONObject.put("token", str3);
            jSONObject.put("task_key", str4);
            jSONObject.put("task_tag", str5);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "sendNewTimeEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LuckyDogAppLog.onAppLogEvent("ug_sdk_luckydog_timer_link", jSONObject);
    }

    public static void sendPopupReceiveEvent(long j, String str, String str2, String str3, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pop_id", j).put("pop_name", LIZ(str)).put("pop_key", str2).put("enter_from", str3).put("is_force", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "sendPopupReceiveEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LuckyDogAppLog.onAppLogEvent("basic_pop_receive", jSONObject);
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        C204938150z.LJII(j, str, str2, str3, z);
        C204938150z.LJIIJ(j, LuckyDialogConstants.PopupStatus.RECEIVE.getStatus());
    }

    public static void LIZLLL(String str, String str2, String str3, String str4, String str5, String str6) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status_type", str);
            jSONObject.put("msg", str2);
            jSONObject.put("token", str3);
            jSONObject.put("task_key", str4);
            jSONObject.put("task_tag", str5);
            jSONObject.put("activity_name", str6);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "sendCountEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LuckyDogAppLog.onAppLogEvent("luckydog_counter_monitor", jSONObject);
    }

    public static void LIZIZ(String str, String str2, String str3, String str4, int i, int i2, float f, float f2, int i3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity_name", str);
            jSONObject.put("task_key", str2);
            jSONObject.put("task_token", str3);
            jSONObject.put("task_key", str2);
            jSONObject.put("component_type", str4);
            jSONObject.put("total_cnt", i);
            jSONObject.put("current_cnt", i2);
            jSONObject.put("target_duration", f);
            jSONObject.put("current_duration", f2);
            jSONObject.put("jump_result", i3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "sendBehaviorTaskCounterClickEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LuckyDogAppLog.onAppLogEvent("task_counter_click", jSONObject);
    }

    public static void LIZJ(float f, int i, int i2, float f2, String str, String str2, String str3, String str4, String str5) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity_name", str);
            jSONObject.put("task_key", str2);
            jSONObject.put("task_token", str3);
            jSONObject.put("task_key", str2);
            jSONObject.put("component_type", str4);
            jSONObject.put("total_cnt", i);
            jSONObject.put("current_cnt", i2);
            jSONObject.put("target_duration", f);
            jSONObject.put("current_duration", f2);
            jSONObject.put("task_status", str5);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "sendBehaviorTaskCounterShowEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LuckyDogAppLog.onAppLogEvent("task_counter_show", jSONObject);
    }
}
