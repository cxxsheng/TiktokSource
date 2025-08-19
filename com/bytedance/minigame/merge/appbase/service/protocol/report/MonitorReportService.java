package com.bytedance.minigame.merge.appbase.service.protocol.report;

import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class MonitorReportService extends ContextService<BdpAppContext> {
    public abstract void reportInvokeApiFail(int i, JSONObject jSONObject);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonitorReportService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void reportStatusRate(String serviceName, int i, JSONObject logExtra) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        BdpAppMonitor.statusRate(getAppContext().getAppInfo(), serviceName, i, logExtra);
    }

    public final void reportMonitorEvent(String serviceName, JSONObject category, JSONObject metric, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        IAppInfo appInfo = getAppContext().getAppInfo();
        BdpAppMonitor.event(appInfo.getSchemeInfo(), appInfo.getMetaInfo(), serviceName, category, metric, jSONObject);
    }
}
