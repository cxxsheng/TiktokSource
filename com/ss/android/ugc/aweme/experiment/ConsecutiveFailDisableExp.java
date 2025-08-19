package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatRecorder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("consecutive_fail_disable_exp")
/* loaded from: classes.dex */
public final class ConsecutiveFailDisableExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ConsecutiveFailDisableExp$isDisable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.ConsecutiveFailDisableExp$isDisable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ConsecutiveFailDisableExp.LIZ;
            boolean z = false;
            int iLIZJ = c385001UvLJ.LIZJ(0, "consecutive_fail_disable_exp", "com/ss/android/ugc/aweme/experiment/ConsecutiveFailDisableExp", "default");
            if (iLIZJ == 0) {
                return Boolean.FALSE;
            }
            if (iLIZJ < 0 && !(!Intrinsics.areEqual(ConsecutiveFailShuntExp.LIZIZ(), ""))) {
                return Boolean.FALSE;
            }
            if (((Keva) Dex2oatRecorder.LIZ.getValue()).getInt("fail_count", 0) >= Math.abs(iLIZJ)) {
                z = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            boolValueOf.booleanValue();
            return boolValueOf;
        }
    });
}
