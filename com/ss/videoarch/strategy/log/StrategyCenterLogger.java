package com.ss.videoarch.strategy.log;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.log.strategyMonitor.BaseLogInfo;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class StrategyCenterLogger {
    public static boolean mInitSlardar;

    public static void reportFeatureData(JSONObject jSONObject) {
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("live_stream_strategy_feature_data", jSONObject, "log.VeLSAppLog", "log.VeLSAppLog", "reportAPPLog", "(Ljava/lang/String;Lorg/json/JSONObject;)V", ProfileManager.VERSION);
    }

    public static void init(Context context, JSONObject jSONObject) {
        final String strOptString;
        String str = (String) LSSettings.inst().getAppInfoForKey("live_stream_strategy_slardar_host", "");
        if (jSONObject != null && context != null && !TextUtils.isEmpty(str)) {
            final HashMap map = new HashMap();
            if (jSONObject.has("oversea") && jSONObject.optInt("oversea") == 1) {
                map.put("oversea", ProfileManager.VERSION);
            }
            try {
                BaseLogInfo.inst();
                jSONObject.put("sdk_version", "1.10.236.1");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.log.StrategyCenterLogger", "in", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (jSONObject.has("app_session_id")) {
                strOptString = jSONObject.optString("app_session_id");
            } else {
                strOptString = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(str);
            sb.append("/monitor/appmonitor/v2/settings");
            List listAsList = Arrays.asList(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://");
            sb2.append(str);
            sb2.append("/monitor/collect/");
            List listAsList2 = Arrays.asList(StringBuilderCache.release(sb2));
            BaseLogInfo.inst();
            SDKMonitorUtils.setConfigUrl(BaseLogInfo.REAL_SDK_APP_ID, listAsList);
            BaseLogInfo.inst();
            SDKMonitorUtils.setDefaultReportUrl(BaseLogInfo.REAL_SDK_APP_ID, listAsList2);
            Context applicationContext = context.getApplicationContext();
            BaseLogInfo.inst();
            SDKMonitorUtils.initMonitor(applicationContext, BaseLogInfo.REAL_SDK_APP_ID, jSONObject, new SDKMonitor.IGetExtendParams() { // from class: com.ss.videoarch.strategy.log.StrategyCenterLogger.1
                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public Map<String, String> getCommonParams() {
                    return map;
                }

                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public String getSessionId() {
                    return strOptString;
                }
            });
            mInitSlardar = true;
        }
    }

    public static void reportMonitorLog(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (mInitSlardar) {
            BaseLogInfo.inst();
            SDKMonitorUtils.getInstance(BaseLogInfo.REAL_SDK_APP_ID).monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        }
    }
}
