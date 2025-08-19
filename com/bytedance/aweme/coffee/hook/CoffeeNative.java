package com.bytedance.aweme.coffee.hook;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class CoffeeNative {
    public static boolean initedJniHook;
    public static boolean libraryLoad;

    public static native void nativeInitJniHook(Method method);

    private native void nativePlaceHolder();

    public static void init() {
        if (!libraryLoad) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("byte_coffee");
            libraryLoad = true;
        }
    }

    public static void initJniHook() {
        if (initedJniHook) {
            return;
        }
        synchronized (CoffeeNative.class) {
            if (initedJniHook) {
                return;
            }
            try {
                nativeInitJniHook(CoffeeNative.class.getDeclaredMethod("nativePlaceHolder", new Class[0]));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.aw.coffee.hoo.CoffeeNative", "initJniHook", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
