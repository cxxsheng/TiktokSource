package com.umeng.message;

import android.content.Context;
import android.content.Intent;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import org.android.agoo.message.MessageReceiverService;

/* loaded from: classes3.dex */
public class UmengMessageIntentReceiverService extends MessageReceiverService {
    @Override // org.android.agoo.message.MessageReceiverService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_umeng_message_UmengMessageIntentReceiverService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_umeng_message_UmengMessageIntentReceiverService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_umeng_message_UmengMessageIntentReceiverService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // org.android.agoo.message.MessageReceiverService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_umeng_message_UmengMessageIntentReceiverService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // org.android.agoo.message.MessageReceiverService
    public String getIntentServiceClassName(Context context) {
        return UmengIntentService.class.getName();
    }

    public static void com_umeng_message_UmengMessageIntentReceiverService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(UmengMessageIntentReceiverService umengMessageIntentReceiverService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        umengMessageIntentReceiverService.com_umeng_message_UmengMessageIntentReceiverService__attachBaseContext$___twin___(context);
    }

    public static int com_umeng_message_UmengMessageIntentReceiverService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(UmengMessageIntentReceiverService umengMessageIntentReceiverService, Intent intent, int i, int i2) {
        int iCom_umeng_message_UmengMessageIntentReceiverService__onStartCommand$___twin___ = umengMessageIntentReceiverService.com_umeng_message_UmengMessageIntentReceiverService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(umengMessageIntentReceiverService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(umengMessageIntentReceiverService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(umengMessageIntentReceiverService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_umeng_message_UmengMessageIntentReceiverService__onStartCommand$___twin___;
    }
}
