package com.bytedance.jarvis.trace.util;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class JNIHook {
    public static final /* synthetic */ int LIZ = 0;

    public static native void nativeInit(Method method);

    public static native void nativePlaceHolder();

    static {
        nativePlaceHolder();
        try {
            nativeInit(JNIHook.class.getDeclaredMethod("nativePlaceHolder", new Class[0]));
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.tra2.uti.JNIHook", "<clinit>", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
