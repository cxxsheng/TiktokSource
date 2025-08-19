package com.bytedance.android.monitorV2.webview;

import O.O;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class HybridMonitorDefault implements IHybridMonitor {
    public HybridMonitorDefault() {
    }

    public HybridMonitorDefault(String str) {
    }

    @Override // com.bytedance.android.monitorV2.webview.IHybridMonitor
    public void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            ApmAgent.monitorEvent(str, null, null, jSONObject2);
            MonitorLog.i("WebViewMonitorDefault", O.C("apm upload: ", str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.hyb25", "mostaanddu", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }
}
