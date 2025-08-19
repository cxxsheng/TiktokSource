package com.bytedance.push;

import X.C0HAY;
import X.C0HZ1;
import X.C0HZ2;
import X.C0HZ3;
import X.C0HZA;
import X.C0HZB;
import X.C0HZC;
import X.C0HZE;
import X.C0HZR;
import X.C0HZS;
import X.C443770HLo;
import X.C446250HVc;
import X.C447300HZd;
import X.RunnableC447690HaG;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.push.PushExternalService;
import com.bytedance.android.service.manager.push.client.intelligence.IClientFeatureService;
import com.bytedance.android.service.manager.push.client.intelligence.IClientIntelligenceService;
import com.bytedance.android.service.manager.push.interfaze.IMultiProcessEventSenderService;
import com.bytedance.android.service.manager.push.monitor.IMultiProcessMonitor;
import com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService;
import com.bytedance.android.service.manager.push.notification.INotificationMonitorService;
import com.bytedance.android.service.manager.push.settings.ISettingsUpdateListener;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.client.intelligence.FeatureCollectionHelper;
import com.bytedance.push.notification.NotificationShowMonitor;
import com.bytedance.push.notification.PushMsgHandler;
import com.bytedance.push.third.PushChannelHelper;
import com.ss.android.message.util.ToolUtils;
import java.util.HashSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PushServiceProvider implements PushExternalService {
    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public IClientIntelligenceService getClientIntelligenceService() {
        return C0HZ3.LJIJJLI.LIZ();
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public IMultiProcessMonitor getIMultiProcessMonitor() {
        return C0HZ3.LJIJJLI.LJIIIIZZ();
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public IMultiProcessEventSenderService getMultiProcessEventSenderService() {
        return C0HZ3.LJIJJLI.LJII();
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public INotificationMonitorService getNotificationMonitorService() {
        return NotificationShowMonitor.inst();
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public IPushSdkMonitorService getPushSdkMonitorService() {
        return C0HZ3.LJIJJLI.LJIILIIL();
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public boolean allowStartNonMainProcess() {
        C0HZ1 c0hz1 = (C0HZ1) C0HZ3.LJIJJLI.LJIIJ();
        c0hz1.LJJ();
        return c0hz1.d;
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public boolean isAppNotifyOpen() {
        C0HZB.LIZIZ().getClass();
        return C0HZB.LJ();
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public boolean isNewUserLaunch() {
        return C0HZ3.LJIJJLI.LIZJ().LJJIIJZLJL;
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public IClientFeatureService getClientFeatureService() {
        return FeatureCollectionHelper.getInstance(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication);
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void tryUpdateSender() {
        C0HZ2 c0hz2LJIILJJIL = C0HZ3.LJIJJLI.LJIILJJIL();
        c0hz2LJIILJJIL.getClass();
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            ThreadPlus.submitRunnable(new C0HZR(c0hz2LJIILJJIL));
        } else {
            c0hz2LJIILJJIL.LIZIZ.LIZJ(false);
        }
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void registerSettingsUpdateListener(ISettingsUpdateListener iSettingsUpdateListener) {
        C0HZB.LIZIZ().LJFF(iSettingsUpdateListener);
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public ProcessEnum getWorkerProcess(Context context) {
        return ((C0HZ1) C0HZ3.LJIJJLI.LJIIJ()).c;
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void triggerSignalReport(String str) {
        C0HZ3.LJIJJLI.LJIILL().triggerSignalReport(str);
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public boolean curIsWorkerProcess(Context context) {
        if (((C0HZ1) C0HZ3.LJIJJLI.LJIIJ()).c == ToolUtils.LJII(context)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void unRegisterSettingsUpdateListener(ISettingsUpdateListener iSettingsUpdateListener) {
        C0HZB c0hzbLIZIZ = C0HZB.LIZIZ();
        synchronized (c0hzbLIZIZ.LIZ) {
            ((HashSet) c0hzbLIZIZ.LIZ).remove(iSettingsUpdateListener);
        }
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void createDefaultChannel(Context context) {
        C0HZ3.LJIJJLI.LJIIIZ().getClass();
        if (context != null && Build.VERSION.SDK_INT >= 26 && !C0HZC.LIZ(context, "push")) {
            ThreadPlus.submitRunnable(new C0HZE(null, context));
        }
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public boolean isSupportSystemPushPermissionDialog(Context context) {
        PushChannelHelper.LJIIJJI(context).getClass();
        Application application = C0HAY.LIZ;
        C0HZS c0hzsLIZIZ = PushChannelHelper.LJIIJJI(application).LIZIZ(10);
        C0HZS c0hzsLIZIZ2 = PushChannelHelper.LJIIJJI(application).LIZIZ(7);
        C0HZS c0hzsLIZIZ3 = PushChannelHelper.LJIIJJI(application).LIZIZ(11);
        if (c0hzsLIZIZ == null || !c0hzsLIZIZ.isPushAvailable(application, 10)) {
            if (c0hzsLIZIZ2 == null || !c0hzsLIZIZ2.isPushAvailable(application, 7)) {
                if (c0hzsLIZIZ3 != null && c0hzsLIZIZ3.isPushAvailable(application, 11)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void onNotificationDelete(long j, JSONObject jSONObject) {
        C447300HZd.LIZ.LJI(j, jSONObject);
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public boolean requestNotificationPermissionBySysDialog(String str, RequestResultCallback requestResultCallback) {
        return PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJIIL(str, null, true, requestResultCallback);
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void requestSettings(List<String> list, boolean z) {
        ThreadPlus.submitRunnable(new RunnableC447690HaG(list, z, false));
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void requestSettingsSynchronous(List<String> list, boolean z) {
        new RunnableC447690HaG(list, z, true).run();
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public String checkAndGetValidChannelId(Context context, String str) {
        C0HZ3.LJIJJLI.LJIIIZ().getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            if (TextUtils.isEmpty(str) || !C0HZC.LIZ(context, str)) {
                return "push";
            }
            return str;
        }
        return str;
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void onContentProviderLaunch(String str, String str2) {
        if (C446250HVc.h == null) {
            synchronized (C446250HVc.class) {
                if (C446250HVc.h == null) {
                    C446250HVc.h = new C446250HVc();
                }
            }
        }
        C446250HVc c446250HVc = C446250HVc.h;
        if (!c446250HVc.f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onContentProviderLaunch]launchMethod:");
            sb.append(str2);
            sb.append(" providerName:");
            sb.append(str);
            C0HZA.LIZIZ("ProcessStartMonitor", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append("$");
            sb2.append(str);
            c446250HVc.LIZLLL(4, StringBuilderCache.release(sb2));
        }
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void showPush(JSONObject jSONObject, int i, String str) throws JSONException {
        ((PushMsgHandler) C0HZ3.LJIJJLI.LJIIJJI()).LJ(str, i, jSONObject, false);
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        C443770HLo.LIZ().getClass();
        C443770HLo.LIZIZ(str, jSONObject, jSONObject2, jSONObject3);
    }

    @Override // com.bytedance.android.service.manager.push.PushExternalService
    public void showPush(JSONObject jSONObject, int i, String str, boolean z) throws JSONException {
        ((PushMsgHandler) C0HZ3.LJIJJLI.LJIIJJI()).LJ(str, i, jSONObject, z);
    }
}
