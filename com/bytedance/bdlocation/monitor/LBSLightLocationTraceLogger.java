package com.bytedance.bdlocation.monitor;

import android.os.Process;
import android.text.TextUtils;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.network.model.GPSResult;
import com.bytedance.bdlocation.network.model.LocationResult;
import com.bytedance.bdlocation.network.response.LocInfoRspData;
import com.bytedance.bdlocation.utils.json.JsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class LBSLightLocationTraceLogger extends AbstractTraceLogger {
    private int isCurrentProcess64Bit() {
        try {
            return Process.is64Bit() ? 1 : 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.mon.LBSLightLocationTraceLogger", "isCurrentProcess64Bit", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }

    public void reportLBSLightLocationSuccess(LocInfoRspData locInfoRspData) throws JSONException {
        boolean z;
        LocationResult locationResult;
        GPSResult gPSResult;
        if (locInfoRspData != null && (locationResult = locInfoRspData.location) != null && (gPSResult = locationResult.gps) != null && (gPSResult.latitude != 0.0d || gPSResult.longitude != 0.0d)) {
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObject = new JSONObject();
        dumpMetricsTo(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        dumpCategoriesTo(jSONObject2);
        JsonUtil.safePutBoolean(jSONObject2, "is_success", true);
        JsonUtil.safePutString(jSONObject2, "sdk_version", "2.17.6-rc.46.1-bugfix");
        JsonUtil.safePutString(jSONObject2, "err_code", "200");
        JsonUtil.safePutBoolean(jSONObject2, "has_valid_location", z);
        JsonUtil.safePutInt(jSONObject2, "is_64_bit", isCurrentProcess64Bit());
        JSONObject jSONObject3 = new JSONObject();
        dumpLogExtrasTo(jSONObject3);
        JsonUtil.safePutString(jSONObject3, "enable_location_opt_bpea_list", BDLocationConfig.getEnableLocationOptBpeaList());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportLBSLightLocationSuccess categories: ");
        sb.append(jSONObject2);
        Logger.i(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reportLBSLightLocationSuccess metrics: ");
        sb2.append(jSONObject);
        Logger.i(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("reportLBSLightLocationSuccess logExtras: ");
        sb3.append(jSONObject3);
        Logger.i(StringBuilderCache.release(sb3));
        LocationMonitorUtil.monitorEvent("lbs_light_location_trace_log", jSONObject2, jSONObject, jSONObject3);
    }

    public void reportLBSLightLocationFailed(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        dumpCategoriesTo(jSONObject);
        JsonUtil.safePutBoolean(jSONObject, "is_success", false);
        JsonUtil.safePutString(jSONObject, "sdk_version", "2.17.6-rc.46.1-bugfix");
        if (!TextUtils.isEmpty(str)) {
            JsonUtil.safePutString(jSONObject, "err_code", str);
        } else {
            JsonUtil.safePutString(jSONObject, "err_code", "-1002");
        }
        JsonUtil.safePutInt(jSONObject, "is_64_bit", isCurrentProcess64Bit());
        JSONObject jSONObject2 = new JSONObject();
        dumpLogExtrasTo(jSONObject2);
        JsonUtil.safePutString(jSONObject2, "enable_location_opt_bpea_list", BDLocationConfig.getEnableLocationOptBpeaList());
        if (!TextUtils.isEmpty(str2)) {
            JsonUtil.safePutString(jSONObject2, "detail_err_msg", str2);
        } else {
            JsonUtil.safePutString(jSONObject2, "detail_err_msg", "empty");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportLBSLightLocationFailed categories: ");
        sb.append(jSONObject);
        Logger.i(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reportLBSLightLocationFailed logExtras: ");
        sb2.append(jSONObject2);
        Logger.i(StringBuilderCache.release(sb2));
        LocationMonitorUtil.monitorEvent("lbs_light_location_trace_log", jSONObject, null, jSONObject2);
    }
}
