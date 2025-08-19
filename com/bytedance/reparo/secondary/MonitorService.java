package com.bytedance.reparo.secondary;

import X.C0IH3;
import X.C1G78;
import X.C435010Guu;
import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.reparo.IReparoConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.BuildConfig;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class MonitorService {
    public static volatile SDKMonitor LIZ;
    public static final Map<String, String> LIZIZ = new HashMap<String, String>() { // from class: com.bytedance.reparo.secondary.MonitorService.1
        {
            put("sdk_init", "sdk_init");
            put("query_remote_patch_info", "remote_patch_query");
            put("patch_download", "patch_download");
            put("patch_install", "patch_install");
            put("patch_update", "patch_update");
            put("so_md5_check", "so_md5_check");
            put("patch_load", "patch_load");
            put("patch_load_duration", "patch_load_duration");
        }
    };
    public static boolean LIZJ = false;
    public static IReparoConfig LIZLLL = null;
    public static Application LJ = null;

    public static SDKMonitor LIZJ() {
        if (LIZ == null) {
            synchronized (MonitorService.class) {
                if (LIZ == null) {
                    LIZ = SDKMonitorUtils.getInstance("7506");
                }
            }
        }
        LIZ();
        return LIZ;
    }

    public static void LIZ() throws JSONException {
        IReparoConfig iReparoConfig;
        if (LIZJ || LJ == null || (iReparoConfig = LIZLLL) == null || !C0IH3.LIZIZ(iReparoConfig.getDeviceId())) {
            return;
        }
        LIZJ = true;
        Application application = LJ;
        String deviceId = LIZLLL.getDeviceId();
        String appId = LIZLLL.getAppId();
        LIZLLL.getChannel();
        String updateVersionCode = LIZLLL.getUpdateVersionCode();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", deviceId);
            jSONObject.put("host_aid", appId);
            jSONObject.put("channel", BuildConfig.BUILD_TYPE);
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, "0.0.4-rc.50");
            jSONObject.put("update_version_code", updateVersionCode);
            jSONObject.put(Constants.PACKAGE_NAME, application.getPackageName());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.reparo.secondary.MonitorService", "in", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        SDKMonitorUtils.setConfigUrl("7506", Collections.singletonList("https://mon.snssdk.com/monitor/appmonitor/v2/settings"));
        SDKMonitorUtils.setDefaultReportUrl("7506", Collections.singletonList("https://mon.snssdk.com/monitor/collect/"));
        SDKMonitorUtils.initMonitor(application, "7506", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.0H8k
            public Map<String, String> LIZ;

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public final String getSessionId() {
                return null;
            }

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public final Map<String, String> getCommonParams() {
                Map<String, String> map = this.LIZ;
                if (map != null) {
                    return map;
                }
                HashMap map2 = new HashMap();
                this.LIZ = map2;
                map2.put("device_manufacturer", Build.MANUFACTURER);
                Map<String, String> map3 = this.LIZ;
                String str = Build.BRAND;
                String strRelease = Build.MODEL;
                if (TextUtils.isEmpty(strRelease)) {
                    if (str == null) {
                        str = "UNKNOWN";
                    }
                    strRelease = str;
                } else if (str != null && !strRelease.contains(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(' ');
                    sb.append(strRelease);
                    strRelease = StringBuilderCache.release(sb);
                }
                map3.put("device_model", strRelease);
                return this.LIZ;
            }
        });
        Logger.LIZJ();
    }

    public static JSONObject LIZIZ(JSONObject jSONObject) {
        boolean z;
        try {
            if (C435010Guu.LIZIZ == -1) {
                C435010Guu.LIZIZ = C435010Guu.LIZ().contains("64") ? 1 : 0;
            }
            boolean z2 = false;
            if (C435010Guu.LIZIZ == 1) {
                z = true;
            } else {
                z = false;
            }
            jSONObject.put("is_64_device", z);
            if (C435010Guu.LIZJ == -1) {
                C435010Guu.LIZJ = C435010Guu.LIZ().contains("86") ? 1 : 0;
            }
            if (C435010Guu.LIZJ == 1) {
                z2 = true;
            }
            jSONObject.put("is_x86_device", z2);
            jSONObject.put("api_level", Build.VERSION.SDK_INT);
            jSONObject.put("sdk_channel", BuildConfig.BUILD_TYPE);
            C1G78 c1g78LIZIZ = C1G78.LIZIZ();
            c1g78LIZIZ.LIZ();
            jSONObject.put("is_64_runtime", c1g78LIZIZ.LIZIZ.getHostAbi().contains("64"));
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.reparo.secondary.MonitorService", "getCommonJson", "java/lang/Throwable", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
