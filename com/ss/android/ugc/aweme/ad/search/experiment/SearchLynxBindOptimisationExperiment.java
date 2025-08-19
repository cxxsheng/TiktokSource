package com.ss.android.ugc.aweme.ad.search.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_lynx_bind_optimisation_enabled")
/* loaded from: classes.dex */
public final class SearchLynxBindOptimisationExperiment {
    public static final SearchLynxBindOptimisationExperiment INSTANCE = new SearchLynxBindOptimisationExperiment();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchLynxBindOptimisationExperiment$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ad.search.experiment.SearchLynxBindOptimisationExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_lynx_bind_optimisation_enabled", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.sea.ex.SearchLynxBindOptimisationExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Boolean.FALSE;
            }
            return (Boolean) objCreateFailure;
        }
    });

    public final boolean getValue() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
