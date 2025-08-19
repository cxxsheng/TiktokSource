package com.ss.android.ugc.aweme.live.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("locallife_dsl_multi_thread_opt")
/* loaded from: classes13.dex */
public final class LiveLocalLifeMultiThreadOPT {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(756));

    public static int LIZ() {
        if (LIZIZ()) {
            return 2;
        }
        return 0;
    }

    public static boolean LIZIZ() {
        if (1 == ((Number) LIZ.getValue()).intValue()) {
            return true;
        }
        return false;
    }
}
