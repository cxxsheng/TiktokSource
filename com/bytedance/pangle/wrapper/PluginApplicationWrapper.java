package com.bytedance.pangle.wrapper;

import android.app.Application;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.crash.Npth;
import com.bytedance.ies.security.lancet.ContextLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.pangle.PluginContext;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.i;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.splash.hook.StartLaunchActivityLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.io.File;

/* loaded from: classes3.dex */
public class PluginApplicationWrapper extends Application {
    public Application mOriginApplication;
    public PluginContext mPluginContext;

    @Override // android.app.Application
    public void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_lancet_ApplicationLifecycleLancet_registerActivityLifecycleCallbacks(this, activityLifecycleCallbacks);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivityForApplication(this, intent);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent, Bundle bundle) {
        com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivityForApplication(this, intent, bundle);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getDataDir() {
        return this.mPluginContext.getDataDir();
    }

    @Override // android.app.Application
    public void onCreate() {
        this.mOriginApplication.onCreate();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mOriginApplication.onLowMemory();
    }

    @Override // android.app.Application
    public void onTerminate() {
        this.mOriginApplication.onTerminate();
    }

    public void com_bytedance_pangle_wrapper_PluginApplicationWrapper__registerActivityLifecycleCallbacks$___twin___(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.mOriginApplication.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mOriginApplication.onConfigurationChanged(configuration);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        this.mOriginApplication.onTrimMemory(i);
    }

    @Override // android.app.Application
    public void registerOnProvideAssistDataListener(Application.OnProvideAssistDataListener onProvideAssistDataListener) {
        this.mOriginApplication.registerOnProvideAssistDataListener(onProvideAssistDataListener);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        this.mOriginApplication.setTheme(i);
    }

    @Override // android.app.Application
    public void unregisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.mOriginApplication.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    @Override // android.app.Application
    public void unregisterOnProvideAssistDataListener(Application.OnProvideAssistDataListener onProvideAssistDataListener) {
        this.mOriginApplication.unregisterOnProvideAssistDataListener(onProvideAssistDataListener);
    }

    public void com_bytedance_pangle_wrapper_PluginApplicationWrapper__startActivity$___twin___(Intent intent) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.mOriginApplication, intent);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivities(Intent[] intentArr) {
        this.mOriginApplication.startActivities(intentArr);
    }

    public void com_bytedance_pangle_wrapper_PluginApplicationWrapper__startActivity$___twin___(Intent intent, Bundle bundle) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.mOriginApplication, intent, bundle);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivities(Intent[] intentArr, Bundle bundle) {
        this.mOriginApplication.startActivities(intentArr, bundle);
    }

    public static void com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_startActivityForApplication(PluginApplicationWrapper pluginApplicationWrapper, Intent intent) {
        JatoBoostLancet.monitorFps();
        PlayerJatoHelper.onStartActivity();
        pluginApplicationWrapper.com_bytedance_pangle_wrapper_PluginApplicationWrapper__startActivity$___twin___(intent);
    }

    public static void INVOKESPECIAL_com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Application application, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.startActivity(intent);
        } else {
            ContextLancet.startActivityDelegate(intent, application, "startActivitySelf1");
            super.startActivity(intent);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity(Application application, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(application, intent);
        } else {
            com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, application, "startActivity1");
            INVOKESPECIAL_com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(application, intent);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet(Application application, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity(application, intent);
        } else {
            com.ss.android.ugc.aweme.lancet.ContextLancet.checkRouteCid(intent);
            INVOKESPECIAL_com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity(application, intent);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity(Application application, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet(application, intent);
        } else {
            StartLaunchActivityLancet.fixLauncherIntent(intent);
            INVOKESPECIAL_com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet(application, intent);
        }
    }

    public static void com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivityForApplication(PluginApplicationWrapper pluginApplicationWrapper, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_startActivityForApplication(pluginApplicationWrapper, intent);
        } else {
            StartLaunchActivityLancet.fixLauncherIntent(intent);
            com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_startActivityForApplication(pluginApplicationWrapper, intent);
        }
    }

    public PluginApplicationWrapper(Application application, PluginContext pluginContext) throws NoSuchFieldException, SecurityException, IllegalArgumentException {
        this.mOriginApplication = application;
        this.mPluginContext = pluginContext;
        try {
            FieldUtils.writeField(this, "mBase", pluginContext);
            if (!i.a()) {
                FieldUtils.writeField(FieldUtils.getField(ContextWrapper.class, "mBase"), this, pluginContext);
            }
        } catch (IllegalAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_lancet_ApplicationLifecycleLancet_registerActivityLifecycleCallbacks(PluginApplicationWrapper pluginApplicationWrapper, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        if (activityLifecycleCallbacks == null) {
            RuntimeException runtimeException = new RuntimeException("cannot register null!!!!!!!!");
            if (!"local_test".equals(AppContextManager.INSTANCE.getChannel())) {
                Npth.reportError(runtimeException);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(runtimeException);
                return;
            }
            throw runtimeException;
        }
        pluginApplicationWrapper.com_bytedance_pangle_wrapper_PluginApplicationWrapper__registerActivityLifecycleCallbacks$___twin___(activityLifecycleCallbacks);
    }

    public static void com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_startActivityForApplication(PluginApplicationWrapper pluginApplicationWrapper, Intent intent, Bundle bundle) {
        JatoBoostLancet.monitorFps();
        PlayerJatoHelper.onStartActivity();
        pluginApplicationWrapper.com_bytedance_pangle_wrapper_PluginApplicationWrapper__startActivity$___twin___(intent, bundle);
    }

    public static void com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivityForApplication(PluginApplicationWrapper pluginApplicationWrapper, Intent intent, Bundle bundle) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_startActivityForApplication(pluginApplicationWrapper, intent, bundle);
        } else {
            StartLaunchActivityLancet.fixLauncherIntent(intent);
            com_bytedance_pangle_wrapper_PluginApplicationWrapper_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_startActivityForApplication(pluginApplicationWrapper, intent, bundle);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startIntentSender(IntentSender intentSender, Intent intent, int i, int i2, int i3) throws IntentSender.SendIntentException {
        this.mOriginApplication.startIntentSender(intentSender, intent, i, i2, i3);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startIntentSender(IntentSender intentSender, Intent intent, int i, int i2, int i3, Bundle bundle) throws IntentSender.SendIntentException {
        this.mOriginApplication.startIntentSender(intentSender, intent, i, i2, i3, bundle);
    }
}
