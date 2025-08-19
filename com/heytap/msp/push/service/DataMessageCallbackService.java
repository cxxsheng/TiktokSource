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
import com.heytap.mcssdk.utils.f;
import com.heytap.msp.push.callback.IDataMessageCallBackService;
import com.heytap.msp.push.mode.DataMessage;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class DataMessageCallbackService extends Service implements IDataMessageCallBackService {
    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_heytap_msp_push_service_DataMessageCallbackService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_heytap_msp_push_service_DataMessageCallbackService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public final int com_heytap_msp_push_service_DataMessageCallbackService__onStartCommand$___twin___(final Intent intent, int i, int i2) {
        f.a(new Runnable() { // from class: com.heytap.msp.push.service.DataMessageCallbackService.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws NumberFormatException {
                PushService.getInstance().innerInit(DataMessageCallbackService.this.getApplicationContext());
                c.a(DataMessageCallbackService.this.getApplicationContext(), intent, DataMessageCallbackService.this);
            }
        });
        return 2;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_heytap_msp_push_service_DataMessageCallbackService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // com.heytap.msp.push.callback.IDataMessageCallBackService
    public void processMessage(Context context, DataMessage dataMessage) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Receive DataMessageCallbackService:messageTitle: ");
        sb.append(dataMessage.getTitle());
        sb.append(" ------content:");
        sb.append(dataMessage.getContent());
        sb.append("------describe:");
        sb.append(dataMessage.getDescription());
        d.b(StringBuilderCache.release(sb));
    }

    public static void com_heytap_msp_push_service_DataMessageCallbackService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(DataMessageCallbackService dataMessageCallbackService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        dataMessageCallbackService.com_heytap_msp_push_service_DataMessageCallbackService__attachBaseContext$___twin___(context);
    }

    public static int com_heytap_msp_push_service_DataMessageCallbackService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(DataMessageCallbackService dataMessageCallbackService, Intent intent, int i, int i2) {
        int iCom_heytap_msp_push_service_DataMessageCallbackService__onStartCommand$___twin___ = dataMessageCallbackService.com_heytap_msp_push_service_DataMessageCallbackService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(dataMessageCallbackService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(dataMessageCallbackService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(dataMessageCallbackService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_heytap_msp_push_service_DataMessageCallbackService__onStartCommand$___twin___;
    }
}
