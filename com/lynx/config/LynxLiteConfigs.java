package com.lynx.config;

import com.lynx.BuildConfig;

/* loaded from: classes46.dex */
public class LynxLiteConfigs {
    public static boolean LIZ() {
        return !BuildConfig.enable_lite.booleanValue();
    }

    public static boolean LIZIZ() {
        return !BuildConfig.enable_lite.booleanValue();
    }

    public static boolean LIZJ() {
        return !BuildConfig.enable_lite.booleanValue();
    }

    public static boolean requireQuickSharedLibrary() {
        return !BuildConfig.enable_lite.booleanValue();
    }
}
