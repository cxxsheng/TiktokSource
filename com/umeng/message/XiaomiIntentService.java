package com.umeng.message;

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
public class XiaomiIntentService extends c {
    @Override // com.umeng.message.c, org.android.agoo.control.BaseIntentService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_umeng_message_XiaomiIntentService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_umeng_message_XiaomiIntentService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_umeng_message_XiaomiIntentService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.umeng.message.c, org.android.agoo.control.BaseIntentService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_umeng_message_XiaomiIntentService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // com.umeng.message.c, org.android.agoo.control.BaseIntentService, android.app.Service
    public /* bridge */ /* synthetic */ IBinder onBind(Intent intent) {
        return super.onBind(intent);
    }

    public static void com_umeng_message_XiaomiIntentService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(XiaomiIntentService xiaomiIntentService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        xiaomiIntentService.com_umeng_message_XiaomiIntentService__attachBaseContext$___twin___(context);
    }

    public static int com_umeng_message_XiaomiIntentService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(XiaomiIntentService xiaomiIntentService, Intent intent, int i, int i2) {
        int iCom_umeng_message_XiaomiIntentService__onStartCommand$___twin___ = xiaomiIntentService.com_umeng_message_XiaomiIntentService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(xiaomiIntentService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(xiaomiIntentService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(xiaomiIntentService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_umeng_message_XiaomiIntentService__onStartCommand$___twin___;
    }
}
