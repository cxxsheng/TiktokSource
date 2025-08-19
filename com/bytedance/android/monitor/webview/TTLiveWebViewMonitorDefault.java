package com.bytedance.android.monitor.webview;

import X.C2337581GVl;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class TTLiveWebViewMonitorDefault implements ITTLiveWebViewMonitor {
    public TTLiveWebViewMonitorDefault() {
    }

    public TTLiveWebViewMonitorDefault(String str) {
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor
    public void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            ApmAgent.monitorEvent(str, null, null, jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon.we.TTLiveWebViewMonitorDefault", "mostaanddu", "java/lang/Throwable", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }
}
