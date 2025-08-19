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

@ABKey("strong_gc_inflater_time_opt")
/* loaded from: classes.dex */
public final class StrongGcInflaterGcTime {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((StrongGcInflaterGcTime$value$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.experiment.StrongGcInflaterGcTime$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Long.valueOf(ABManager.getInstance().getLongValue(true, "strong_gc_inflater_time_opt", 31744, -1L));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.StrongGcInflaterGcTime$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy = StrongGcInflaterGcTime.LIZ;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = -1L;
            }
            return (Long) objCreateFailure;
        }
    });

    public static long LIZ() {
        return ((Number) LIZ.getValue()).longValue();
    }
}
