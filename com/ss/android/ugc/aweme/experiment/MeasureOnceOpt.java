package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("measure_once_opt")
/* loaded from: classes22.dex */
public final class MeasureOnceOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS326S0000000_28.get$arr$(279));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
