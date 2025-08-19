package com.bytedance.mira.plugin.classloader;

import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class NativeClassLoaderHelper {
    public static native boolean initPluginSize(int i);

    public static native boolean registerClassLoader(Object obj, int i, int i2);

    public static native boolean startHook();

    public static native boolean stopHook();

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("native_classloader");
    }
}
