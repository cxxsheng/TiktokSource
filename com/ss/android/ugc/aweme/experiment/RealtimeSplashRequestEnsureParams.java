package com.ss.android.ugc.aweme.experiment;

import X.C997103oM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("realtime_splash_request_ensure_params")
/* loaded from: classes21.dex */
public final class RealtimeSplashRequestEnsureParams {
    public static volatile boolean LIZJ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(778));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(777));
    public static final Object LIZLLL = new Object();

    @JvmStatic
    public static final void LIZIZ() {
        ((Keva) LIZ.getValue()).storeInt("realtime_splash_request_ensure_params", ABManager.getInstance().getIntValue(true, "realtime_splash_request_ensure_params", 31744, 0));
    }

    @JvmStatic
    public static final void LIZ() {
        Object objCreateFailure;
        if (((Number) LIZIZ.getValue()).intValue() == 1 && !LIZJ) {
            Object obj = LIZLLL;
            synchronized (obj) {
                if (!LIZJ) {
                    try {
                        C997103oM.LIZ.LIZLLL("cold_boot_ensure_splash_request_params", false);
                        obj.wait(PageSessionHandleDelay.DEFAULT);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.rea43", "enscompins3", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    C997103oM.LIZ.LJI("cold_boot_ensure_splash_request_params", false);
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                        LIZLLL.notifyAll();
                    }
                }
            }
        }
    }
}
