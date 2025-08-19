package com.ss.ugc.android.cachalot.common.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_async_fix")
/* loaded from: classes15.dex */
public final class AsyncFixAB {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(630));
        LIZ = lazy;
        boolean z2 = true;
        if ((((Number) lazy.getValue()).intValue() & 1) > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if ((((Number) lazy.getValue()).intValue() & 2) <= 0) {
            z2 = false;
        }
        LIZJ = z2;
    }
}
