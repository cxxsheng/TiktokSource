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

@ABKey("splash_ad_check_duplicate")
/* loaded from: classes.dex */
public final class SplashAdCheckDuplicateExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SplashAdCheckDuplicateExperiment$strategy$2) new Function0<Integer>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdCheckDuplicateExperiment$strategy$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "splash_ad_check_duplicate", 31744, 0));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ab.SplashAdCheckDuplicateExperiment$strategy$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = 0;
            }
            return (Integer) objCreateFailure;
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SplashAdCheckDuplicateExperiment$enableCheck$2) new Function0<Boolean>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdCheckDuplicateExperiment$enableCheck$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (((Number) SplashAdCheckDuplicateExperiment.LIZ.getValue()).intValue() != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((SplashAdCheckDuplicateExperiment$enableDelete$2) new Function0<Boolean>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdCheckDuplicateExperiment$enableDelete$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if (((Number) SplashAdCheckDuplicateExperiment.LIZ.getValue()).intValue() == 2) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
