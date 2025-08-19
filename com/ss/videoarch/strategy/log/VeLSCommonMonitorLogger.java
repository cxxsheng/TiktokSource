package com.ss.videoarch.strategy.log;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.log.strategyMonitor.BaseLogInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class VeLSCommonMonitorLogger {
    public static void onSDKStart() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("duration", BaseLogInfo.inst().mSDKStartCostTime);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.log.VeLSCommonMonitorLogger", "onSDKStart", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            jSONObject = null;
        }
        StrategyCenterLogger.reportMonitorLog("sdk_start", null, jSONObject, null);
    }

    public static void onSettingsUpdate(int i, int i2, int i3, String str, String str2) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUploadStrategyMonitorLog != 1) {
            return;
        }
        try {
            jSONObject = new JSONObject();
            jSONObject.put("request_cost", i3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.log.VeLSCommonMonitorLogger", "onSettingsUpdate", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            jSONObject = null;
        }
        try {
            jSONObject2 = new JSONObject();
            jSONObject2.put("request_id", str2).put("code", i2).put("index", i).put("settings_info", str);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.vid8.str.log.VeLSCommonMonitorLogger", "onSettingsUpdate", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            jSONObject2 = null;
        }
        StrategyCenterLogger.reportMonitorLog("settings_update", jSONObject2, jSONObject, null);
    }
}
