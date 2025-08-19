package com.vivo.push.sdk.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.vivo.push.sdk.a;
import com.vivo.push.util.ContextDelegate;
import com.vivo.push.util.t;

/* loaded from: classes3.dex */
public class CommandService extends Service {
    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_vivo_push_sdk_service_CommandService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_vivo_push_sdk_service_CommandService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_vivo_push_sdk_service_CommandService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onCreate() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(" -- oncreate ");
        sb.append(getPackageName());
        t.c("CommandService", StringBuilderCache.release(sb));
        super.onCreate();
        a.a().a(ContextDelegate.getContext(getApplicationContext()));
    }

    public boolean a(String str) {
        return "com.vivo.pushservice.action.RECEIVE".equals(str);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        t.c("CommandService", "onBind initSuc: ");
        return null;
    }

    public static void com_vivo_push_sdk_service_CommandService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(CommandService commandService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        commandService.com_vivo_push_sdk_service_CommandService__attachBaseContext$___twin___(context);
    }

    public int com_vivo_push_sdk_service_CommandService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(" -- onStartCommand ");
        sb.append(getPackageName());
        t.c("CommandService", StringBuilderCache.release(sb));
        if (intent == null) {
            stopSelf();
            return 2;
        }
        if (!a(intent.getAction())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getPackageName());
            sb2.append(" receive invalid action ");
            sb2.append(intent.getAction());
            t.a("CommandService", StringBuilderCache.release(sb2));
            stopSelf();
            return 2;
        }
        try {
            a.a().a(getClass().getName());
            a.a().a(intent);
        } catch (Exception e) {
            t.a("CommandService", "onStartCommand -- error", e);
        }
        stopSelf();
        return 2;
    }

    public static int com_vivo_push_sdk_service_CommandService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(CommandService commandService, Intent intent, int i, int i2) {
        int iCom_vivo_push_sdk_service_CommandService__onStartCommand$___twin___ = commandService.com_vivo_push_sdk_service_CommandService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(commandService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(commandService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(commandService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_vivo_push_sdk_service_CommandService__onStartCommand$___twin___;
    }
}
