package com.heytap.msp.push.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.PushService;
import com.heytap.mcssdk.c;
import com.heytap.mcssdk.utils.d;
import com.heytap.msp.push.callback.IDataMessageCallBackService;
import com.heytap.msp.push.mode.DataMessage;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class CompatibleDataMessageCallbackService extends Service implements IDataMessageCallBackService {
    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_heytap_msp_push_service_CompatibleDataMessageCallbackService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_heytap_msp_push_service_CompatibleDataMessageCallbackService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public final int com_heytap_msp_push_service_CompatibleDataMessageCallbackService__onStartCommand$___twin___(Intent intent, int i, int i2) throws NumberFormatException {
        PushService.getInstance().innerInit(getApplicationContext());
        c.a(getApplicationContext(), intent, this);
        return 2;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_heytap_msp_push_service_CompatibleDataMessageCallbackService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // com.heytap.msp.push.callback.IDataMessageCallBackService
    public void processMessage(Context context, DataMessage dataMessage) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Receive CompatibleDataMessageCallbackService:messageTitle: ");
        sb.append(dataMessage.getTitle());
        sb.append(" ------content:");
        sb.append(dataMessage.getContent());
        sb.append("------describe:");
        sb.append(dataMessage.getDescription());
        d.b(StringBuilderCache.release(sb));
    }

    public static void com_heytap_msp_push_service_CompatibleDataMessageCallbackService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(CompatibleDataMessageCallbackService compatibleDataMessageCallbackService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        compatibleDataMessageCallbackService.com_heytap_msp_push_service_CompatibleDataMessageCallbackService__attachBaseContext$___twin___(context);
    }

    public static int com_heytap_msp_push_service_CompatibleDataMessageCallbackService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(CompatibleDataMessageCallbackService compatibleDataMessageCallbackService, Intent intent, int i, int i2) throws NumberFormatException {
        int iCom_heytap_msp_push_service_CompatibleDataMessageCallbackService__onStartCommand$___twin___ = compatibleDataMessageCallbackService.com_heytap_msp_push_service_CompatibleDataMessageCallbackService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(compatibleDataMessageCallbackService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(compatibleDataMessageCallbackService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(compatibleDataMessageCallbackService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_heytap_msp_push_service_CompatibleDataMessageCallbackService__onStartCommand$___twin___;
    }
}
