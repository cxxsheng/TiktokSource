package com.ss.android.ugc.core.fastloader.util;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsHttpCall;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ParseRequestInfoUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(688));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(689));

    public static SsHttpCall LIZ(Call call) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(call, "call");
        if (call instanceof SsHttpCall) {
            return (SsHttpCall) call;
        }
        try {
            if (Intrinsics.areEqual(call.getClass(), (Class) LIZ.getValue())) {
                Lazy lazy = LIZIZ;
                ((Field) lazy.getValue()).setAccessible(true);
                if (((Field) lazy.getValue()).get(call) instanceof SsHttpCall) {
                    Object obj = ((Field) lazy.getValue()).get(call);
                    if (obj != null) {
                        return (SsHttpCall) obj;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.retrofit2.SsHttpCall<*>");
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.co.fastloader.uti.ParseRequestInfoUtil", "parseHttpCall", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
