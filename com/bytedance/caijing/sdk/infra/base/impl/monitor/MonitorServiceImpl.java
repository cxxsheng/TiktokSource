package com.bytedance.caijing.sdk.infra.base.impl.monitor;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.caijing.sdk.infra.base.api.monitor.IALogActiveUploadObserver;
import com.bytedance.caijing.sdk.infra.base.api.monitor.MonitorService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class MonitorServiceImpl implements MonitorService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.monitor.MonitorService
    public final boolean checkInstallAPM() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.apm.impl.ApmAgentServiceImpl");
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.mon.MonitorServiceImpl", "checkInstallAPM", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.monitor.MonitorService
    public final void monitorCommonLog(String aid, String logType, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(logType, "logType");
        SDKMonitorUtils.getInstance(aid).monitorCommonLog(logType, jSONObject);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.monitor.MonitorService
    public void onApmMonitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        MonitorUtils.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.monitor.MonitorService
    public final void monitorStatusRate(String aid, String serviceName, int i, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        SDKMonitorUtils.getInstance(aid).monitorStatusRate(serviceName, i, jSONObject);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.monitor.MonitorService
    public final void activeUploadAlog(String str, long j, long j2, String str2, final IALogActiveUploadObserver iALogActiveUploadObserver) {
        ApmAgent.activeUploadAlog(str, j, j2, str2, new com.bytedance.apm.alog.IALogActiveUploadObserver() { // from class: com.bytedance.caijing.sdk.infra.base.impl.monitor.MonitorServiceImpl.activeUploadAlog.1
            @Override // com.bytedance.apm.alog.IALogActiveUploadObserver
            public final void flushAlogDataToFile() {
                IALogActiveUploadObserver iALogActiveUploadObserver2 = iALogActiveUploadObserver;
                if (iALogActiveUploadObserver2 != null) {
                    iALogActiveUploadObserver2.flushAlogDataToFile();
                }
            }
        });
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.monitor.MonitorService
    public final void monitorEvent(String aid, String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        SDKMonitorUtils.getInstance(aid).monitorEvent(serviceName, jSONObject, jSONObject2, jSONObject3);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.monitor.MonitorService
    public final void monitorStatusAndDuration(String aid, String serviceName, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        SDKMonitorUtils.getInstance(aid).monitorStatusAndDuration(serviceName, i, jSONObject, jSONObject2);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.monitor.MonitorService
    public final void initSDKMonitor(Context context, String aid, List<String> configUrl, List<String> reprotUrl, JSONObject header) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(configUrl, "configUrl");
        Intrinsics.checkNotNullParameter(reprotUrl, "reprotUrl");
        Intrinsics.checkNotNullParameter(header, "header");
        SDKMonitorUtils.setConfigUrl(aid, configUrl);
        SDKMonitorUtils.setDefaultReportUrl(aid, reprotUrl);
        SDKMonitorUtils.initMonitor(context, aid, header, new SDKMonitor.IGetExtendParams() { // from class: com.bytedance.caijing.sdk.infra.base.impl.monitor.MonitorServiceImpl.initSDKMonitor.1
            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public final Map<String, String> getCommonParams() {
                return null;
            }

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public final String getSessionId() {
                return null;
            }
        });
    }
}
