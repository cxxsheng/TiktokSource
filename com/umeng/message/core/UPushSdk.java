package com.umeng.message.core;

import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class UPushSdk {
    public static Application a;

    public static Context getContext() {
        Application application = a;
        if (application != null) {
            return application;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            Application application2 = (Application) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getApplication", new Class[0]), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("currentActivityThread", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]), new Object[0]);
            a = application2;
            if (application2 != null) {
                return application2;
            }
        } catch (Exception unused) {
        }
        throw new IllegalStateException("u-push context is null! make sure PushAgent.setup(...) be called in Application.onCreate().");
    }

    public static void init(Context context) {
        if (context != null) {
            if (a == null) {
                a = (Application) context.getApplicationContext();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }
}
