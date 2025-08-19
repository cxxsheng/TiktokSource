package com.ss.android.ugc.aweme.familiar.performance.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("familiar_inflater_fix_opt")
/* loaded from: classes.dex */
public final class FamiliarInflaterFixOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FamiliarInflaterFixOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.familiar.performance.exp.FamiliarInflaterFixOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "familiar_inflater_fix_opt", 31744, 0));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.pe.exp1.FamiliarInflaterFixOpt$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy = FamiliarInflaterFixOpt.LIZ;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0;
            }
            return (Integer) objCreateFailure;
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
