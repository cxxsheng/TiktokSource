package com.umeng.message;

import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.umeng.mc.p.d;
import com.umeng.message.common.UPLog;

/* loaded from: classes3.dex */
public abstract class UmengMessageService extends d {
    @Override // com.umeng.mc.p.d, com.umeng.mc.p.c, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_umeng_message_UmengMessageService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_umeng_message_UmengMessageService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_umeng_message_UmengMessageService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    public abstract void onMessage(Context context, Intent intent);

    @Override // com.umeng.mc.p.d, com.umeng.mc.p.c, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_umeng_message_UmengMessageService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // com.umeng.mc.p.d, com.umeng.mc.p.c
    public void onHandleWork(Intent intent) {
        try {
            onMessage(this, intent);
            String stringExtra = intent.getStringExtra("body");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("message:");
            sb.append(stringExtra);
            UPLog.d("Msg", StringBuilderCache.release(sb));
        } catch (Throwable unused) {
        }
    }

    public static void com_umeng_message_UmengMessageService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(UmengMessageService umengMessageService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        umengMessageService.com_umeng_message_UmengMessageService__attachBaseContext$___twin___(context);
    }

    public static int com_umeng_message_UmengMessageService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(UmengMessageService umengMessageService, Intent intent, int i, int i2) {
        int iCom_umeng_message_UmengMessageService__onStartCommand$___twin___ = umengMessageService.com_umeng_message_UmengMessageService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(umengMessageService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(umengMessageService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(umengMessageService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_umeng_message_UmengMessageService__onStartCommand$___twin___;
    }
}
