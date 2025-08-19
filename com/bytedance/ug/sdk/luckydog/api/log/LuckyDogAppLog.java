package com.bytedance.ug.sdk.luckydog.api.log;

import O.O;
import X.C1155730g4W;
import X.C1156590g5u;
import X.C1156610g5w;
import X.C1160960gCx;
import X.C151N;
import X.C151U;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogEventConfig;
import com.bytedance.ug.sdk.luckydog.api.eventsample.LuckyEventSampleManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogUtils;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.service.ILuckyCatService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class LuckyDogAppLog {
    public static void requestExcitingVideoAd(JSONObject jSONObject) {
        onAppLogEvent("ug_sdk_luckycat_exciting_video_ad_request", jSONObject);
    }

    public static void LIZIZ(String str, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (str == null) {
            return;
        }
        if (jSONObject == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        } else {
            try {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.log.LuckyDogAppLog", "printAppLogEvent", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e("LuckyDogAppLog", th.getMessage());
                return;
            }
        }
        LuckyDogLogger.d("LuckyDogAppLog_event:".concat(str), O.C(", data: ", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
    }

    public static void onAppLogEvent(String str, JSONObject jSONObject) {
        try {
            LuckyEventSampleManager.LJI.getClass();
            if (C1156610g5w.LIZ().LIZ(str)) {
                LIZ(str, jSONObject);
                if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
                    LIZIZ(str, jSONObject);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.log.LuckyDogAppLog", "onAppLogEvent", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogAppLog", e.getMessage());
        }
    }

    public static void LIZ(String str, JSONObject jSONObject) {
        Object obj;
        Object obj2;
        if (str == null) {
            return;
        }
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        luckyDogApiConfigManager.getClass();
        ILuckyDogEventConfig iLuckyDogEventConfig = LuckyDogApiConfigManager.LJIIIIZZ;
        if (iLuckyDogEventConfig != null) {
            if (jSONObject == null) {
                try {
                    jSONObject = new JSONObject();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.log.LuckyDogAppLog", "onAppLogEventReal", "java/lang/Throwable", ProfileManager.VERSION);
                    LuckyDogLogger.e("LuckyDogAppLog", th.getLocalizedMessage());
                }
            }
            jSONObject.put("luckydog_api_verison", LuckyDogUtils.getLuckyDogApiVersionName());
            jSONObject.put("luckydog_sdk_verison", LuckyDogUtils.getLuckyDogSdkVersionName());
            String str2 = "0";
            if (!luckyDogApiConfigManager.isTeenMode()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            jSONObject.put("is_teen_mode", obj);
            jSONObject.put("params_for_special", "luckydog_sdk");
            C151U c151u = C151N.LIZ;
            jSONObject.put("static_settings_version", C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.STATIC));
            jSONObject.put("dynamic_settings_version", C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.DYNAMIC));
            jSONObject.put("poll_settings_version", C151N.LIZJ(ILuckyDogCommonSettingsService.Channel.POLL));
            jSONObject.put("event_time_ms", TimeManager.inst().getCurrentTimeStamp());
            jSONObject.put("local_time_ms", System.currentTimeMillis());
            if (C1155730g4W.LIZ().contains(str)) {
                if (LifecycleSDK.LIZ()) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                jSONObject.put("startup_type", obj2);
                if (SharePrefHelper.getInstance().getPref("lucky_new_install", 0) != 2) {
                    str2 = ProfileManager.VERSION;
                }
                jSONObject.put("first_open_app", str2);
                jSONObject.put("device_score", C1156590g5u.LIZ());
                jSONObject.put("network_quality_info", TTNetInit.getEffectiveConnectionType());
                ILuckyCatService iLuckyCatService = (ILuckyCatService) UgServiceMgr.get(ILuckyCatService.class);
                if (iLuckyCatService != null) {
                    jSONObject.put("lucky_session_id", iLuckyCatService.LJFF());
                    jSONObject.put("lucky_session_id_time", iLuckyCatService.LJJLIIIIJ());
                }
            }
            int i = C1160960gCx.LIZ;
            if (C1160960gCx.LIZLLL(str, jSONObject)) {
                return;
            }
            iLuckyDogEventConfig.onAppLogEvent(str, jSONObject);
        }
    }

    public static void sendExcitingVideoAdRusult(boolean z, int i, JSONObject jSONObject) throws JSONException {
        String str;
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.log.LuckyDogAppLog", "sendExcitingVideoAdRusult", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (z) {
            str = "succ";
        } else {
            str = "fail";
        }
        jSONObject.put("luckycat_sdk_is_succ", str);
        jSONObject.put("luckycat_sdk_error_code", i);
        onAppLogEvent("ug_sdk_luckycat_exciting_video_ad_result", jSONObject);
    }
}
