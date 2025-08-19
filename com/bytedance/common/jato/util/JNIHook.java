package com.bytedance.common.jato.util;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class JNIHook {
    public static void init() {
    }

    public static native void nativeInit(Method method, int i);

    public static native void nativePlaceHolder();

    static {
        nativePlaceHolder();
        try {
            Method declaredMethod = JNIHook.class.getDeclaredMethod("nativePlaceHolder", new Class[0]);
            nativeInit(declaredMethod, declaredMethod.getModifiers());
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.uti.JNIHook", "<clinit>", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
