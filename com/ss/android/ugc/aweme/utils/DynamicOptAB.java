package com.ss.android.ugc.aweme.utils;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_dynamic_opt")
/* loaded from: classes15.dex */
public final class DynamicOptAB {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(597));
        LIZ = lazy;
        boolean z2 = false;
        if ((((Number) lazy.getValue()).intValue() & 2) > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if ((((Number) lazy.getValue()).intValue() & 1) > 0) {
            z2 = true;
        }
        LIZJ = z2;
    }
}
