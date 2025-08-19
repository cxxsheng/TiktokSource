package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@ABKey("AnrLockThreadPriortyOpt")
/* loaded from: classes35.dex */
public final class AnrLockThreadPriortyOpt {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS337S0000000_39.get$arr$(477));
        LIZ = lazy;
        if (((Number) lazy.getValue()).intValue() <= 20 && ((Number) lazy.getValue()).intValue() >= -20) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }
}
