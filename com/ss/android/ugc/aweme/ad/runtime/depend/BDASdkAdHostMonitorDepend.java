package com.ss.android.ugc.aweme.ad.runtime.depend;

import com.bytedance.android.ad.sdk.api.monitor.IAdHostMonitorDepend;
import com.bytedance.apm.ApmAgent;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class BDASdkAdHostMonitorDepend implements IAdHostMonitorDepend {
    @Override // com.bytedance.android.ad.sdk.api.monitor.IAdHostMonitorDepend
    public final void monitorCommonLog(String logType, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(logType, "logType");
        TerminalMonitor.monitorCommonLog(logType, jSONObject);
    }

    @Override // com.bytedance.android.ad.sdk.api.monitor.IAdHostMonitorDepend
    public final void ensureNotReachHere(Throwable e, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(e, "e");
        EnsureManager.ensureNotReachHere(e, str, map);
    }

    @Override // com.bytedance.android.ad.sdk.api.monitor.IAdHostMonitorDepend
    public final void monitorStatusRate(String serviceName, int i, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        TerminalMonitor.monitorStatusRate(serviceName, i, jSONObject);
    }

    @Override // com.bytedance.android.ad.sdk.api.monitor.IAdHostMonitorDepend
    public final void monitorEvent(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        ApmAgent.monitorEvent(serviceName, jSONObject, jSONObject2, jSONObject3);
    }

    @Override // com.bytedance.android.ad.sdk.api.monitor.IAdHostMonitorDepend
    public final void monitorStatusAndDuration(String serviceName, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        TerminalMonitor.monitorStatusAndDuration(serviceName, i, jSONObject, jSONObject2);
    }
}
