package com.xiaomi.mipush.sdk;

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
public class SmpPushMessageHandler extends PushMessageHandler {
    @Override // com.xiaomi.mipush.sdk.PushMessageHandler, com.xiaomi.mipush.sdk.BaseService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_xiaomi_mipush_sdk_SmpPushMessageHandler_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_xiaomi_mipush_sdk_SmpPushMessageHandler__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_xiaomi_mipush_sdk_SmpPushMessageHandler__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageHandler, com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_xiaomi_mipush_sdk_SmpPushMessageHandler_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public static void com_xiaomi_mipush_sdk_SmpPushMessageHandler_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(SmpPushMessageHandler smpPushMessageHandler, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        smpPushMessageHandler.com_xiaomi_mipush_sdk_SmpPushMessageHandler__attachBaseContext$___twin___(context);
    }

    public static int com_xiaomi_mipush_sdk_SmpPushMessageHandler_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(SmpPushMessageHandler smpPushMessageHandler, Intent intent, int i, int i2) {
        int iCom_xiaomi_mipush_sdk_SmpPushMessageHandler__onStartCommand$___twin___ = smpPushMessageHandler.com_xiaomi_mipush_sdk_SmpPushMessageHandler__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(smpPushMessageHandler.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(smpPushMessageHandler.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(smpPushMessageHandler.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_xiaomi_mipush_sdk_SmpPushMessageHandler__onStartCommand$___twin___;
    }
}
