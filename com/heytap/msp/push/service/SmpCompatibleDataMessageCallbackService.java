package com.heytap.msp.push.service;

import android.content.Context;
import android.content.Intent;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class SmpCompatibleDataMessageCallbackService extends CompatibleDataMessageCallbackService {
    @Override // com.heytap.msp.push.service.CompatibleDataMessageCallbackService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_heytap_msp_push_service_SmpCompatibleDataMessageCallbackService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_heytap_msp_push_service_SmpCompatibleDataMessageCallbackService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_heytap_msp_push_service_SmpCompatibleDataMessageCallbackService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.heytap.msp.push.service.CompatibleDataMessageCallbackService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_heytap_msp_push_service_SmpCompatibleDataMessageCallbackService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public static void com_heytap_msp_push_service_SmpCompatibleDataMessageCallbackService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(SmpCompatibleDataMessageCallbackService smpCompatibleDataMessageCallbackService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        smpCompatibleDataMessageCallbackService.com_heytap_msp_push_service_SmpCompatibleDataMessageCallbackService__attachBaseContext$___twin___(context);
    }

    public static int com_heytap_msp_push_service_SmpCompatibleDataMessageCallbackService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(SmpCompatibleDataMessageCallbackService smpCompatibleDataMessageCallbackService, Intent intent, int i, int i2) {
        int iCom_heytap_msp_push_service_SmpCompatibleDataMessageCallbackService__onStartCommand$___twin___ = smpCompatibleDataMessageCallbackService.com_heytap_msp_push_service_SmpCompatibleDataMessageCallbackService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(smpCompatibleDataMessageCallbackService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(smpCompatibleDataMessageCallbackService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(smpCompatibleDataMessageCallbackService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_heytap_msp_push_service_SmpCompatibleDataMessageCallbackService__onStartCommand$___twin___;
    }
}
