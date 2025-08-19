package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_quality_background_fix")
/* loaded from: classes15.dex */
public final class SearchQualityBackgroundFixExp {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(437));
        LIZ = lazy;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 1) {
            z = false;
        }
        LIZIZ = z;
        ((Number) lazy.getValue()).intValue();
    }
}
