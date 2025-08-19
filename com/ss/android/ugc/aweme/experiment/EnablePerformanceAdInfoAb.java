package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_performance_ad_info")
/* loaded from: classes.dex */
public final class EnablePerformanceAdInfoAb {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((EnablePerformanceAdInfoAb$CONFIG$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.EnablePerformanceAdInfoAb$CONFIG$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_performance_ad_info", 31744, 1));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.EnablePerformanceAdInfoAb$CONFIG$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy = EnablePerformanceAdInfoAb.LIZ;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 1;
            }
            return (Integer) objCreateFailure;
        }
    });
}
