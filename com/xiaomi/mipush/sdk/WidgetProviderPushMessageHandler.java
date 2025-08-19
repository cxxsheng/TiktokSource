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
public class WidgetProviderPushMessageHandler extends PushMessageHandler {
    @Override // com.xiaomi.mipush.sdk.PushMessageHandler, com.xiaomi.mipush.sdk.BaseService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_xiaomi_mipush_sdk_WidgetProviderPushMessageHandler_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_xiaomi_mipush_sdk_WidgetProviderPushMessageHandler__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_xiaomi_mipush_sdk_WidgetProviderPushMessageHandler__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageHandler, com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_xiaomi_mipush_sdk_WidgetProviderPushMessageHandler_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public static void com_xiaomi_mipush_sdk_WidgetProviderPushMessageHandler_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(WidgetProviderPushMessageHandler widgetProviderPushMessageHandler, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        widgetProviderPushMessageHandler.com_xiaomi_mipush_sdk_WidgetProviderPushMessageHandler__attachBaseContext$___twin___(context);
    }

    public static int com_xiaomi_mipush_sdk_WidgetProviderPushMessageHandler_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(WidgetProviderPushMessageHandler widgetProviderPushMessageHandler, Intent intent, int i, int i2) {
        int iCom_xiaomi_mipush_sdk_WidgetProviderPushMessageHandler__onStartCommand$___twin___ = widgetProviderPushMessageHandler.com_xiaomi_mipush_sdk_WidgetProviderPushMessageHandler__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(widgetProviderPushMessageHandler.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(widgetProviderPushMessageHandler.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(widgetProviderPushMessageHandler.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_xiaomi_mipush_sdk_WidgetProviderPushMessageHandler__onStartCommand$___twin___;
    }
}
