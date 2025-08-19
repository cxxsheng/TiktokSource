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
public class UmengIntentService extends c {
    @Override // com.umeng.message.c, org.android.agoo.control.BaseIntentService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_umeng_message_UmengIntentService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_umeng_message_UmengIntentService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_umeng_message_UmengIntentService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.umeng.message.c, org.android.agoo.control.BaseIntentService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_umeng_message_UmengIntentService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // com.umeng.message.c, org.android.agoo.control.BaseIntentService, android.app.Service
    public /* bridge */ /* synthetic */ IBinder onBind(Intent intent) {
        return super.onBind(intent);
    }

    public static void com_umeng_message_UmengIntentService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(UmengIntentService umengIntentService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        umengIntentService.com_umeng_message_UmengIntentService__attachBaseContext$___twin___(context);
    }

    public static int com_umeng_message_UmengIntentService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(UmengIntentService umengIntentService, Intent intent, int i, int i2) {
        int iCom_umeng_message_UmengIntentService__onStartCommand$___twin___ = umengIntentService.com_umeng_message_UmengIntentService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(umengIntentService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(umengIntentService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(umengIntentService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_umeng_message_UmengIntentService__onStartCommand$___twin___;
    }
}
