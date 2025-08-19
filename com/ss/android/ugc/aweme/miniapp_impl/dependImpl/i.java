package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import X.C21685819nB;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class i implements IMonitorDepend {
    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend
    public final void onActivityCreate(String str) {
        AppLog.onActivityCreate(str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend
    public final void monitorCommonLog(String str, JSONObject jSONObject) {
        MonitorUtils.monitorCommonLog(str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend
    public final void onEventV3(String str, JSONObject jSONObject) {
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.MonitorImpl", "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.MonitorImpl", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend
    public final void onEventV3(String str, Map map) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, (Map<String, String>) map, "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.MonitorImpl", "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.MonitorImpl", "onEventV3", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend
    public final void monitorStatusRate(String str, int i, JSONObject jSONObject) {
        MonitorUtils.monitorStatusRate(str, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend
    public final void onPause(Context context, String str, int i) {
        if (!((Boolean) C21685819nB.LIZLLL.getValue()).booleanValue()) {
            AppLog.onPause(context, str, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend
    public final void onResume(Context context, String str, int i) {
        ALog.i("RouteMonitorManager", "miniapp or minigame onResume is called.");
        RouteMonitor.LJJJJLL().LJJ();
        if (!((Boolean) C21685819nB.LIZLLL.getValue()).booleanValue()) {
            AppLog.onResume(context, str, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend
    public final void track(String str, List<String> list, long j, String str2, JSONObject jSONObject) {
        ISendTrackService.CC.get().track(str, list, Long.valueOf(j), str2, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend
    public final void onEventV1(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        AppLog.onEvent(context, str, str2, str3, j, j2, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend
    public final void mobClick(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        try {
            if (TextUtils.equals(jSONObject.optString("is_ad_event"), ProfileManager.VERSION)) {
                FeedRawAdLogServiceImpl.LJLLI().onV1AdEvent(context, str2, str3, jSONObject, String.valueOf(j), Long.valueOf(j2));
            } else {
                TeaAgent.onEvent(context, str, str2, str3, j, j2, jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.mon16", "mcl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
