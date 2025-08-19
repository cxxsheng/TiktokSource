package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("compilation_play_finish_strategy")
/* loaded from: classes24.dex */
public final class CompilationPlayFinishExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(287));

    public static boolean LIZIZ() {
        if ((!ComplianceServiceProvider.businessService().isGuestMode()) && ((Number) LIZ.getValue()).intValue() == 3) {
            return true;
        }
        return false;
    }

    public static boolean LIZ() {
        if (!ComplianceServiceProvider.businessService().isGuestMode()) {
            Lazy lazy = LIZ;
            if (((Number) lazy.getValue()).intValue() == 2 || ((Number) lazy.getValue()).intValue() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }
}
