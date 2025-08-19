package com.ss.android.ugc.aweme.continueplay;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("continue_play_time_mob")
/* loaded from: classes12.dex */
public final class ContinuePlayTimeMobExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(174));

    public static boolean LIZ() {
        if (!((Boolean) LIZ.getValue()).booleanValue() && !ContinuePlayConditionOpt.LIZ()) {
            return false;
        }
        return true;
    }
}
