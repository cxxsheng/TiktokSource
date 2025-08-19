package com.ss.android.ugc.aweme.homepage.dialog.source;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PopViewTriggerIdentifyKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(350));

    public static final String LIZ(Trigger trigger) {
        Object objCreateFailure;
        Throwable cause;
        TriggerIdentifyValue triggerIdentifyValueIdentify;
        Intrinsics.checkNotNullParameter(trigger, "<this>");
        Object obj = null;
        try {
            TriggerIdentifyValue triggerIdentifyValue = (TriggerIdentifyValue) ((Map) LIZ.getValue()).get(trigger);
            if (triggerIdentifyValue == null || (objCreateFailure = triggerIdentifyValue.getValue()) == null) {
                TriggerIdentify triggerIdentify = (TriggerIdentify) trigger.getClass().getAnnotation(TriggerIdentify.class);
                if (triggerIdentify != null && (triggerIdentifyValueIdentify = triggerIdentify.identify()) != null) {
                    objCreateFailure = triggerIdentifyValueIdentify.getValue();
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.di.sou.pop29", "gide1saf1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null && (cause = thM1869exceptionOrNullimpl.getCause()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(cause);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }
}
