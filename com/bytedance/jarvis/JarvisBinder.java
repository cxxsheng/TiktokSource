package com.bytedance.jarvis;

import com.GlobalProxyLancet;

/* loaded from: classes13.dex */
public class JarvisBinder {
    public static native long nativeGetLatestBinderCalleeTime();

    public static native long nativeGetLatestBinderCallerTime();

    public static native boolean nativeInit();

    public static native void nativeUninit();

    public static void uninit() {
        nativeUninit();
    }

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("jarvis-binder");
    }

    public static long getLatestBinderCalleeTime() {
        return nativeGetLatestBinderCalleeTime();
    }

    public static long getLatestBinderCallerTime() {
        return nativeGetLatestBinderCallerTime();
    }

    public static boolean init() {
        return nativeInit();
    }
}
