package com.bytedance.sysoptimizer.javahook;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class ProxyClass {
    private Method getMethod(String str, Class<?>[] clsArr, boolean z) {
        try {
            return (Method) AHook.callOrigin("getMethod(Ljava/lang/String;[Ljava/lang/Class;Z)Ljava/lang/reflect/Method;", this, str, clsArr, Boolean.valueOf(z));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.javahook.ProxyClass", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
