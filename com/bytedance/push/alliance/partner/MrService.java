package com.bytedance.push.alliance.partner;

import X.C0HTH;
import X.C440770HAa;
import android.content.Context;
import android.content.Intent;
import android.media.MediaRoute2ProviderService;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import com.bytedance.alliance.base.component.BaseProvider;
import com.bytedance.alliance.bean.PassData;
import com.bytedance.alliance.bean.WakeUpLog;
import com.bytedance.alliance.bean.WakeupComponentType;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.alliance.partner.MrService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* loaded from: classes3.dex */
public class MrService extends MediaRoute2ProviderService {
    public boolean a;
    public boolean b;

    @Override // android.app.Service
    public final void onCreate() {
        C0HTH.LIZ("MrServiceDepths", "onCreate");
        super.onCreate();
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.media.MediaRoute2ProviderService, android.app.Service
    public final IBinder onBind(Intent intent) {
        this.a = BaseProvider.getAndSetFirstProcess();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onBind]isFirstProcess:");
        sb.append(this.a);
        C0HTH.LIZ("MrServiceDepths", StringBuilderCache.release(sb));
        return super.onBind(intent);
    }

    @Override // android.media.MediaRoute2ProviderService
    public final void onDiscoveryPreferenceChanged(final RouteDiscoveryPreference routeDiscoveryPreference) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onDiscoveryPreferenceChanged]preferredFeatures:");
        sb.append(routeDiscoveryPreference);
        sb.append(" ");
        sb.append(this);
        C0HTH.LIZ("MrServiceDepths", StringBuilderCache.release(sb));
        super.onDiscoveryPreferenceChanged(routeDiscoveryPreference);
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HVr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final MrService mrService = this.b;
                RouteDiscoveryPreference routeDiscoveryPreference2 = routeDiscoveryPreference;
                mrService.getClass();
                List<String> preferredFeatures = routeDiscoveryPreference2.getPreferredFeatures();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onDiscoveryPreferenceChangedInternal]preferredFeatures:");
                sb2.append(preferredFeatures);
                sb2.append(" ");
                sb2.append(mrService);
                C0HTH.LIZ("MrServiceDepths", StringBuilderCache.release(sb2));
                PassData passDataLIZ = C446420HVt.LIZ(preferredFeatures);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[onDiscoveryPreferenceChangedInternal]passData:");
                sb3.append(passDataLIZ);
                C0HTH.LIZ("MrServiceDepths", StringBuilderCache.release(sb3));
                if (passDataLIZ != null) {
                    mrService.b = true;
                    if (TextUtils.equals(passDataLIZ.i, mrService.getPackageName())) {
                        C0HTH.LIZ("MrServiceDepths", "[onDiscoveryPreferenceChangedInternal]try partner is self,kill self");
                        ToolUtils.LJJIJ();
                        return;
                    }
                    WakeUpLog wakeUpLog = new WakeUpLog();
                    wakeUpLog.b = passDataLIZ.i;
                    wakeUpLog.c = passDataLIZ.j;
                    wakeUpLog.a = "mr_service";
                    wakeUpLog.d = passDataLIZ.c;
                    wakeUpLog.e = mrService.getClass().getName();
                    C0HWX c0hwx = C443700HLh.LIZ;
                    ((C446540HWf) c0hwx.LJIILIIL()).LJIILIIL(mrService, passDataLIZ, wakeUpLog, mrService.a, null, WakeupComponentType.SERVICE);
                    C446410HVs c446410HVsLJJIII = ((C0HWM) c0hwx.LJIIJJI()).LIZLLL(mrService).LJJIII();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[onDiscoveryPreferenceChangedInternal]autoStopMrService:");
                    sb4.append(c446410HVsLJJIII.LJII);
                    C0HTH.LIZ("MrServiceDepths", StringBuilderCache.release(sb4));
                    if (!c446410HVsLJJIII.LJII) {
                        return;
                    }
                    C0HTH.LIZ("MrServiceDepths", "[onDiscoveryPreferenceChangedInternal]stopSelf");
                    mrService.stopSelf();
                    return;
                }
                C0HTH.LIZ("MrServiceDepths", "[onDiscoveryPreferenceChangedInternal]invoke refreshMediaRouteService");
                C0HWX c0hwx2 = C443700HLh.LIZ;
                c0hwx2.LJIIIZ().getClass();
                if (Build.VERSION.SDK_INT >= 30) {
                    C440770HAa.LIZJ().LIZLLL(new RunnableC446390HVq(mrService));
                }
                if (!mrService.b) {
                    C0HTH.LIZ("MrServiceDepths", "[onDiscoveryPreferenceChangedInternal]invalid mr depths,report monitor");
                    PushServiceManager.get().getPushExternalService().getPushSdkMonitorService().onInvalidMrDepths(mrService, preferredFeatures);
                    C446410HVs c446410HVsLJJIII2 = ((C0HWM) c0hwx2.LJIIJJI()).LIZLLL(mrService).LJJIII();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[onDiscoveryPreferenceChangedInternal]killSelfAfterInvalidMr:");
                    sb5.append(c446410HVsLJJIII2.LJFF);
                    sb5.append(" disableMrAfterInvalidMr:");
                    sb5.append(c446410HVsLJJIII2.LIZJ);
                    C0HTH.LIZ("MrServiceDepths", StringBuilderCache.release(sb5));
                    if (c446410HVsLJJIII2.LIZJ) {
                        ToolUtils.LJJIJLIJ(mrService, MrService.class.getName(), false);
                    }
                    if (!c446410HVsLJJIII2.LJFF) {
                        return;
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("[onDiscoveryPreferenceChangedInternal]kill self after ");
                    sb6.append(c446410HVsLJJIII2.LJI);
                    C0HTH.LIZ("MrServiceDepths", StringBuilderCache.release(sb6));
                    C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HTm
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            mrService.stopSelf();
                            ToolUtils.LJJIJ();
                        }
                    }, c446410HVsLJJIII2.LJI);
                    return;
                }
                C0HTH.LIZ("MrServiceDepths", "[onDiscoveryPreferenceChangedInternal]valid extra from");
            }
        });
    }

    @Override // android.media.MediaRoute2ProviderService
    public final void onReleaseSession(long j, String str) {
        C0HTH.LIZ("MrServiceDepths", "onReleaseSession");
    }

    @Override // android.media.MediaRoute2ProviderService
    public final void onDeselectRoute(long j, String str, String str2) {
        C0HTH.LIZ("MrServiceDepths", "onDeselectRoute");
    }

    @Override // android.media.MediaRoute2ProviderService
    public final void onSelectRoute(long j, String str, String str2) {
        C0HTH.LIZ("MrServiceDepths", "onSelectRoute");
    }

    @Override // android.media.MediaRoute2ProviderService
    public final void onSetRouteVolume(long j, String str, int i) {
        C0HTH.LIZ("MrServiceDepths", "onSetRouteVolume");
    }

    @Override // android.media.MediaRoute2ProviderService
    public final void onSetSessionVolume(long j, String str, int i) {
        C0HTH.LIZ("MrServiceDepths", "onSetRouteVolume");
    }

    @Override // android.media.MediaRoute2ProviderService
    public final void onTransferToRoute(long j, String str, String str2) {
        C0HTH.LIZ("MrServiceDepths", "onTransferToRoute");
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        C0HTH.LIZ("MrServiceDepths", "onStartCommand");
        super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }

    @Override // android.media.MediaRoute2ProviderService
    public final void onCreateSession(long j, String str, String str2, Bundle bundle) {
        C0HTH.LIZ("MrServiceDepths", "onCreateSession");
    }
}
