package com.bytedance.bdlocation.monitor;

import android.content.Context;
import android.util.Log;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.utils.json.JsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class LocationMonitorUtil {
    public static boolean sIsInit;
    public static volatile SDKMonitor sSDKMonitor;

    public static JSONObject getHeader() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutString(jSONObject, "device_id", BDLocationConfig.getDeviceId());
        JsonUtil.safePutString(jSONObject, "host_aid", BDLocationConfig.getAppId());
        JsonUtil.safePutString(jSONObject, "sdk_version", BDLocationConfig.getSdkVersion());
        JsonUtil.safePutString(jSONObject, "channel", BDLocationConfig.getChannel());
        JsonUtil.safePutString(jSONObject, Constants.EXTRA_KEY_APP_VERSION, BDLocationConfig.getAppVersion());
        JsonUtil.safePutString(jSONObject, "update_version_code", BDLocationConfig.getUpdateVersionCode());
        JsonUtil.safePutString(jSONObject, Constants.PACKAGE_NAME, BDLocationConfig.getPackageName());
        return jSONObject;
    }

    public static void monitorEvent(String str) {
        monitorEvent(str, null, null, null);
    }

    public static void init(Context context) {
        if (!sIsInit && context != null) {
            SDKMonitorUtils.setConfigUrl(BDLocationConfig.getSlardarAid(), Arrays.asList("https://mon.snssdk.com/monitor/appmonitor/v2/settings"));
            SDKMonitorUtils.setDefaultReportUrl(BDLocationConfig.getSlardarAid(), Arrays.asList("https://mon.snssdk.com/monitor/collect/"));
            SDKMonitorUtils.initMonitor(context, BDLocationConfig.getSlardarAid(), getHeader(), new SDKMonitor.IGetExtendParams() { // from class: com.bytedance.bdlocation.monitor.LocationMonitorUtil.1
                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public Map<String, String> getCommonParams() {
                    return BDLocationConfig.getCommonParams();
                }

                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public String getSessionId() {
                    return BDLocationConfig.getSessionId();
                }
            });
            sSDKMonitor = SDKMonitorUtils.getInstance(BDLocationConfig.getSlardarAid());
            sIsInit = true;
        }
    }

    public static void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        monitorEvent(str, jSONObject, jSONObject2, null);
    }

    public static void monitorException(Throwable th, String str, Map<String, String> map) {
        if (sSDKMonitor == null) {
            return;
        }
        try {
            new JSONObject().put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
            if (map == null) {
                map = new HashMap<>();
            }
            if (th != null) {
                EnsureManager.ensureNotReachHere(th, str, map);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bdl.mon.LocationMonitorUtil", "moexc", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (sSDKMonitor != null) {
            sSDKMonitor.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        }
    }

    public static void monitorEventWithException(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, Throwable th) {
        if (jSONObject != null && th != null) {
            try {
                jSONObject.put("throwable", Log.getStackTraceString(th));
                monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.bdl.mon.LocationMonitorUtil", "monitorEventWithException", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
