package com.bytedance.news.common.settings.internal;

import android.app.Application;
import android.content.Context;

/* loaded from: classes37.dex */
public class GlobalConfig {
    public static volatile Context sContext;

    public static Context getContext() {
        checkConfig();
        return sContext;
    }

    public static void checkConfig() {
        if (sContext == null) {
            synchronized (GlobalConfig.class) {
                if (sContext == null) {
                    throw new IllegalStateException("SettingsManager尚未被配置");
                }
            }
        }
    }

    public static synchronized void init(Context context) {
        if (sContext == null) {
            if (context instanceof Application) {
                sContext = context;
            } else {
                sContext = context.getApplicationContext();
            }
        }
    }
}
