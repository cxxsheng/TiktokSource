package com.bytedance.bdlocation.monitor;

import com.GlobalProxyLancet;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.utils.json.JsonUtil;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class LocationExtraDataTraceLogger extends AbstractTraceLogger {
    public static final String SDK_INT = "sdk_int";

    private JSONObject getCategory() {
        JSONObject jSONObject = new JSONObject();
        dumpCategoriesTo(jSONObject);
        return jSONObject;
    }

    private JSONObject getExtra() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.safePutLong(jSONObject, "timestamp", System.currentTimeMillis());
        return jSONObject;
    }

    private JSONObject getMetric() {
        JSONObject jSONObject = new JSONObject();
        dumpMetricsTo(jSONObject);
        return jSONObject;
    }

    public void locationExtraDataSuccessReport() throws JSONException {
        JSONObject category = getCategory();
        JSONObject metric = getMetric();
        JSONObject extra = getExtra();
        JsonUtil.safePutBoolean(category, "is_success", true);
        JsonUtil.safePutString(category, "err_code", "200");
        JsonUtil.safePutString(category, "err_msg", "success");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationTraceLogger category:");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(category));
        Logger.i(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LocationTraceLogger   metric:");
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(metric));
        Logger.i(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("LocationTraceLogger    extra:");
        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(extra));
        Logger.i(StringBuilderCache.release(sb3));
        LocationMonitorUtil.monitorEvent("event_bd_location_extra_date_trace_log", category, metric, extra);
    }

    public void locationExtraDataErrorReport(BDLocationException bDLocationException) throws JSONException {
        JSONObject category = getCategory();
        JSONObject metric = getMetric();
        JSONObject extra = getExtra();
        JsonUtil.safePutBoolean(category, "is_success", false);
        if (bDLocationException != null) {
            JsonUtil.safePutString(category, "err_code", bDLocationException.getCode());
            JsonUtil.safePutString(category, "err_msg", bDLocationException.getMessage());
            JsonUtil.safePutString(extra, "detail_err_msg", bDLocationException.getDetailMessage());
        } else {
            JsonUtil.safePutString(category, "err_code", "-1002");
            JsonUtil.safePutString(category, "err_msg", "exception is null");
        }
        LocationMonitorUtil.monitorEvent("event_bd_location_extra_date_trace_log", category, metric, extra);
    }
}
