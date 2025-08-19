package com.bytedance.bdp.app.miniapp.business.unisus;

import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.slardar.UnisusSlardarService;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnisusSlardarServiceImpl extends UnisusSlardarService {
    public final String LIZ;

    public UnisusSlardarServiceImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = "UnisusSlardar";
    }

    public final JSONObject LIZ(Map<String, ?> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.bu.uni3.uni28", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e(this.LIZ, th);
        }
        return jSONObject;
    }

    @Override // com.bytedance.unisus.uniservice.slardar.UnisusSlardarService
    public void monitorEvent(String name, Map<String, Double> metric, Map<String, String> category, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(extra, "extra");
        BdpLogger.i(this.LIZ, name);
        AppBrandMonitor.event(null, null, null, name, LIZ(category), LIZ(metric), LIZ(extra));
    }
}
