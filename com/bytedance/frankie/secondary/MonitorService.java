package com.bytedance.frankie.secondary;

import X.C1785220wRp;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class MonitorService {
    public static volatile SDKMonitor LIZ;
    public static final Map<String, String> LIZIZ = new HashMap<String, String>() { // from class: com.bytedance.frankie.secondary.MonitorService.1
        {
            put("sdk_init", "sdk_init");
            put("query_remote_patch_info", "remote_patch_query");
            put("patch_download", "patch_download");
            put("patch_install", "patch_install");
            put("patch_update", "patch_update");
            put("so_md5_check", "so_md5_check");
            put("patch_load", "patch_load");
            put("rollback", "rollback");
        }
    };

    public static SDKMonitor LIZIZ() {
        if (LIZ == null) {
            synchronized (MonitorService.class) {
                if (LIZ == null) {
                    LIZ = SDKMonitorUtils.getInstance("3912");
                }
            }
        }
        return LIZ;
    }

    public static void LIZ(String str, String str2, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("tag", str);
            jSONObject.putOpt("error_msg", str2);
            jSONObject.putOpt("throwable", C1785220wRp.LIZ(th));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.fra4.secondary.MonitorService", "commonErrorLog", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZIZ().monitorStatusAndEvent("common_error", 1, new JSONObject(), new JSONObject(), jSONObject);
    }

    public static void LIZJ(Application application, String str, String str2, String str3, String str4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", str);
            jSONObject.put("host_aid", str2);
            jSONObject.put("channel", str3);
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, "2.2.9-alpha.19");
            jSONObject.put("update_version_code", str4);
            jSONObject.put(Constants.PACKAGE_NAME, application.getPackageName());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.fra4.secondary.MonitorService", "in", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        SDKMonitorUtils.setConfigUrl("3912", Collections.singletonList("https://mon.zijieapi.com/monitor/appmonitor/v2/settings"));
        SDKMonitorUtils.setDefaultReportUrl("3912", Collections.singletonList("https://mon.zijieapi.com/monitor/collect/"));
        SDKMonitorUtils.initMonitor(application, "3912", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.13KX
            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public final Map<String, String> getCommonParams() {
                return null;
            }

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public final String getSessionId() {
                return null;
            }
        });
    }
}
