package com.ss.android.ugc.aweme.feed.long_press_panel.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey(preciseExperiment = true, value = "lpp_view_measure_opt")
/* loaded from: classes.dex */
public final class LPPViewMeasureOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LPPViewMeasureOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPViewMeasureOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                boolean z = false;
                if (ABManager.getInstance().getIntValue(true, "lpp_view_measure_opt", 31744, 0) == 1) {
                    z = true;
                }
                objCreateFailure = Boolean.valueOf(z);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lon1.ab.LPPViewMeasureOpt$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Boolean.FALSE;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
