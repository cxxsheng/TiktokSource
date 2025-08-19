package com.bytedance.bdlocation.monitor;

import com.bytedance.bdlocation.log.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class InfoRequestQPSOptTraceLogger extends AbstractTraceLogger {
    public void monitorInfoRequestQPSOptEvent() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        dumpCategoriesTo(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        dumpMetricsTo(jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        dumpLogExtrasTo(jSONObject3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitorInfoRequestQPSOptEvent categories: ");
        sb.append(jSONObject);
        Logger.i(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("monitorInfoRequestQPSOptEvent metrics: ");
        sb2.append(jSONObject2);
        Logger.i(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("monitorInfoRequestQPSOptEvent logExtras: ");
        sb3.append(jSONObject3);
        Logger.i(StringBuilderCache.release(sb3));
        LocationMonitorUtil.monitorEvent("event_info_qps_opt", jSONObject, jSONObject2, jSONObject3);
    }
}
