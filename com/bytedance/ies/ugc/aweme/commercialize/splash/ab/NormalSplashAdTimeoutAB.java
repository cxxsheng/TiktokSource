package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("normal_splash_ad_timeout")
/* loaded from: classes.dex */
public final class NormalSplashAdTimeoutAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NormalSplashAdTimeoutAB$timeout$2) new Function0<Long>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.ab.NormalSplashAdTimeoutAB$timeout$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Long.valueOf(ABManager.getInstance().getLongValue(true, "normal_splash_ad_timeout", 31744, 0L));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ab.NormalSplashAdTimeoutAB$timeout$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = NormalSplashAdTimeoutAB.LIZ;
                objCreateFailure = 0L;
            }
            return (Long) objCreateFailure;
        }
    });

    public static long LIZ() {
        return ((Number) LIZ.getValue()).longValue();
    }
}
