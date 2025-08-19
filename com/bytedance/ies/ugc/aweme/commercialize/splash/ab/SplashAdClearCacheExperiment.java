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

@ABKey("splash_ad_clear_cache_new")
/* loaded from: classes.dex */
public final class SplashAdClearCacheExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SplashAdClearCacheExperiment$cleanTiming$2) new Function0<Integer>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdClearCacheExperiment$cleanTiming$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "splash_ad_clear_cache_new", 31744, 0));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ab.SplashAdClearCacheExperiment$cleanTiming$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = 0;
            }
            return (Integer) objCreateFailure;
        }
    });
}
