package com.tt.miniapp.livecast.core.serivce;

import android.content.Context;
import android.content.Intent;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.tt.miniapp.livecast.core.LiveCastForegroundServiceHelper;

/* loaded from: classes3.dex */
public final class HostLiveCastForegroundService extends LiveCastForegroundServiceHelper.LiveCastForegroundService {
    @Override // com.tt.miniapp.livecast.core.LiveCastForegroundServiceHelper.LiveCastForegroundService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_tt_miniapp_livecast_core_serivce_HostLiveCastForegroundService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_tt_miniapp_livecast_core_serivce_HostLiveCastForegroundService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_tt_miniapp_livecast_core_serivce_HostLiveCastForegroundService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.tt.miniapp.livecast.core.LiveCastForegroundServiceHelper.LiveCastForegroundService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_tt_miniapp_livecast_core_serivce_HostLiveCastForegroundService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public static void com_tt_miniapp_livecast_core_serivce_HostLiveCastForegroundService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(HostLiveCastForegroundService hostLiveCastForegroundService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        hostLiveCastForegroundService.com_tt_miniapp_livecast_core_serivce_HostLiveCastForegroundService__attachBaseContext$___twin___(context);
    }

    public static int com_tt_miniapp_livecast_core_serivce_HostLiveCastForegroundService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(HostLiveCastForegroundService hostLiveCastForegroundService, Intent intent, int i, int i2) {
        int iCom_tt_miniapp_livecast_core_serivce_HostLiveCastForegroundService__onStartCommand$___twin___ = hostLiveCastForegroundService.com_tt_miniapp_livecast_core_serivce_HostLiveCastForegroundService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(HostLiveCastForegroundService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(HostLiveCastForegroundService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(HostLiveCastForegroundService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_tt_miniapp_livecast_core_serivce_HostLiveCastForegroundService__onStartCommand$___twin___;
    }
}
