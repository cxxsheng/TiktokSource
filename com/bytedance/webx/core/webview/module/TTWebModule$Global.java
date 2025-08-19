package com.bytedance.webx.core.webview.module;

import X.C0H2P;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class TTWebModule$Global {
    public static void preconnectUrl(String url, int i) throws InvocationTargetException {
        Object objCreateFailure;
        Method method;
        C0H2P c0h2p = C0H2P.LIZ;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            synchronized (c0h2p) {
                if (C0H2P.LIZJ == null) {
                    Class<?> cls = C0H2P.LIZIZ;
                    if (cls != null) {
                        method = cls.getMethod("preconnectUrl", String.class, Integer.TYPE);
                    } else {
                        method = null;
                    }
                    C0H2P.LIZJ = method;
                }
            }
            Method method2 = C0H2P.LIZJ;
            Intrinsics.checkNotNull(method2);
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, null, new Object[]{url, Integer.valueOf(i)});
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.webx.ba.uti.TTWebUtilsInternal", "pre17ur", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl == null) {
        } else {
            throw new InvocationTargetException(thM1869exceptionOrNullimpl);
        }
    }
}
