package com.bytedance.pangle.service;

import android.app.IntentService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.transform.ZeusTransformUtils;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public abstract class PluginIntentService extends IntentService implements a {
    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_bytedance_pangle_service_PluginIntentService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_bytedance_pangle_service_PluginIntentService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_bytedance_pangle_service_PluginIntentService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.IntentService, android.app.Service, com.bytedance.pangle.service.a
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_bytedance_pangle_service_PluginIntentService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public Object createActivityManagerProxy() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(getClassLoader(), new Class[]{GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityManager")}, new InvocationHandler() { // from class: com.bytedance.pangle.service.PluginIntentService.1
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                String name = method.getName();
                name.getClass();
                if (!name.equals("getForegroundServiceType")) {
                    if (!name.equals("stopServiceToken")) {
                        return null;
                    }
                    com.bytedance.pangle.service.a.a aVarB = com.bytedance.pangle.service.a.a.b();
                    PluginIntentService pluginIntentService = PluginIntentService.this;
                    return Boolean.valueOf(aVarB.a(new ComponentName(pluginIntentService, pluginIntentService.getClass().getName())));
                }
                return 0;
            }
        });
    }

    public PluginIntentService(String str) {
        super(str);
    }

    @Override // com.bytedance.pangle.service.a
    public void attach(Plugin plugin) {
        boolean z;
        attachBaseContext(ZeusTransformUtils.wrapperContext2Application(Zeus.getAppApplication(), plugin.mPkgName));
        try {
            FieldUtils.writeField(this, "mActivityManager", createActivityManagerProxy());
            FieldUtils.writeField(this, "mClassName", getClass().getName());
            FieldUtils.writeField(this, "mApplication", Zeus.getAppApplication());
            if (getApplicationInfo().targetSdkVersion < 5) {
                z = true;
            } else {
                z = false;
            }
            FieldUtils.writeField(this, "mStartCompatibility", Boolean.valueOf(z));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.se.PluginIntentService", "att", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/service_pangle", "hook activityManager failed!", e);
        }
    }

    public static void com_bytedance_pangle_service_PluginIntentService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(PluginIntentService pluginIntentService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        pluginIntentService.com_bytedance_pangle_service_PluginIntentService__attachBaseContext$___twin___(context);
    }

    public static int com_bytedance_pangle_service_PluginIntentService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(PluginIntentService pluginIntentService, Intent intent, int i, int i2) {
        int iCom_bytedance_pangle_service_PluginIntentService__onStartCommand$___twin___ = pluginIntentService.com_bytedance_pangle_service_PluginIntentService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(pluginIntentService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(pluginIntentService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(pluginIntentService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_bytedance_pangle_service_PluginIntentService__onStartCommand$___twin___;
    }
}
