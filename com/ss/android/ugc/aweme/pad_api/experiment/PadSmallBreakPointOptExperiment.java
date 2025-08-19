package com.ss.android.ugc.aweme.pad_api.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("pad_small_break_point_opt")
/* loaded from: classes13.dex */
public final class PadSmallBreakPointOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(787));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZIZ() {
        if (LIZ() != 2 && LIZ() != 3) {
            return false;
        }
        return true;
    }
}
