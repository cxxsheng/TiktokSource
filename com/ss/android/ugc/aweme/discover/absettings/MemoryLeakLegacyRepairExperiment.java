package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("memory_leak_legacy_repair")
/* loaded from: classes15.dex */
public final class MemoryLeakLegacyRepairExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(82));

    public static boolean LIZ() {
        if (SearchAbPreloadExp.LIZIZ) {
            if (((Number) LIZ.getValue()).intValue() != 1) {
                return false;
            }
            return true;
        }
        if (ABManager.getInstance().getIntValue(true, "memory_leak_legacy_repair", 31744, 1) != 1) {
            return false;
        }
        return true;
    }
}
