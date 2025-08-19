package com.bytedance.map.api.monitor;

import X.C920300Zwn;
import android.content.Context;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class MapMonitorUtil {
    public static boolean LIZ;
    public static SDKMonitor LIZIZ;

    public static void init(Context context, final IMonitorDepend iMonitorDepend) throws JSONException {
        if (!LIZ && context != null && iMonitorDepend != null) {
            SDKMonitorUtils.setConfigUrl("366174", iMonitorDepend.getConfigUrls());
            SDKMonitorUtils.setDefaultReportUrl("366174", iMonitorDepend.getReportUrls());
            JSONObject jSONObject = new JSONObject();
            C920300Zwn.LIZLLL(jSONObject, "sdk_version", "1.10.0-rc.11");
            C920300Zwn.LIZLLL(jSONObject, "host_aid", iMonitorDepend.getAppId());
            C920300Zwn.LIZLLL(jSONObject, "device_id", iMonitorDepend.getDeviceId());
            C920300Zwn.LIZLLL(jSONObject, Constants.PACKAGE_NAME, iMonitorDepend.getPackageName());
            C920300Zwn.LIZLLL(jSONObject, "channel", iMonitorDepend.getChannel());
            C920300Zwn.LIZLLL(jSONObject, Constants.EXTRA_KEY_APP_VERSION, iMonitorDepend.getAppVersion());
            C920300Zwn.LIZLLL(jSONObject, "update_version_code", iMonitorDepend.getUpdateVersion());
            SDKMonitorUtils.initMonitor(context, "366174", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.1A1Q
                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public final Map<String, String> getCommonParams() {
                    return iMonitorDepend.getCommonParams();
                }

                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public final String getSessionId() {
                    return iMonitorDepend.getSessionId();
                }
            });
            LIZIZ = SDKMonitorUtils.getInstance("366174");
            LIZ = true;
        }
    }

    public static void LIZ(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        SDKMonitor sDKMonitor = LIZIZ;
        if (sDKMonitor != null) {
            sDKMonitor.monitorEvent(str, jSONObject, jSONObject2, null);
        }
    }
}
