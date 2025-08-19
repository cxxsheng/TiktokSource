package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("common_stack_opt")
/* loaded from: classes22.dex */
public final class CommonStackTraceExp {
    public static final Lazy LIZ;

    public static final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    static {
        new CommonStackTraceExp();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(267));
    }
}
