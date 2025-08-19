package kotlinx.coroutines.internal;

import X.C443270HJq;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes3.dex */
public final class StackTraceRecoveryKt {
    public static final StackTraceElement ARTIFICIAL_FRAME;
    public static final String baseContinuationImplClassName;
    public static final String stackTraceRecoveryClassName;

    public static final <E extends Throwable> E recoverStackTrace(E e) {
        return e;
    }

    static {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object obj = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        Object obj2 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        Exception exc = new Exception();
        String simpleName = C443270HJq.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_COROUTINE");
        sb.append('.');
        sb.append(simpleName);
        ARTIFICIAL_FRAME = new StackTraceElement(StringBuilderCache.release(sb), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("kotlin.coroutines.jvm.internal.BaseContinuationImpl").getCanonicalName();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
            obj2 = objCreateFailure;
        }
        baseContinuationImplClassName = (String) obj2;
        try {
            objCreateFailure2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("kotlinx.coroutines.internal.StackTraceRecoveryKt").getCanonicalName();
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure2) == null) {
            obj = objCreateFailure2;
        }
        stackTraceRecoveryClassName = (String) obj;
    }
}
