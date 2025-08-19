package com.ss.android.ugc.aweme.pinch.pip.experiment;

import X.C2264731Dds;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("pinch_pip_enable")
/* loaded from: classes12.dex */
public final class FeedPIPFeatExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(756));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1 && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            if (!C2264731Dds.LIZIZ() || !C2264731Dds.LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
