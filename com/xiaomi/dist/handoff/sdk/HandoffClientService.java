package com.xiaomi.dist.handoff.sdk;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public final class HandoffClientService extends Service {
    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_xiaomi_dist_handoff_sdk_HandoffClientService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_xiaomi_dist_handoff_sdk_HandoffClientService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_xiaomi_dist_handoff_sdk_HandoffClientService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_xiaomi_dist_handoff_sdk_HandoffClientService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public static void com_xiaomi_dist_handoff_sdk_HandoffClientService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(HandoffClientService handoffClientService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        handoffClientService.com_xiaomi_dist_handoff_sdk_HandoffClientService__attachBaseContext$___twin___(context);
    }

    public static int com_xiaomi_dist_handoff_sdk_HandoffClientService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(HandoffClientService handoffClientService, Intent intent, int i, int i2) {
        int iCom_xiaomi_dist_handoff_sdk_HandoffClientService__onStartCommand$___twin___ = handoffClientService.com_xiaomi_dist_handoff_sdk_HandoffClientService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(HandoffClientService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(HandoffClientService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(HandoffClientService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_xiaomi_dist_handoff_sdk_HandoffClientService__onStartCommand$___twin___;
    }
}
