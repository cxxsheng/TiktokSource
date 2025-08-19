package com.ss.android.ugc.aweme.mix.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("poi_footprint_compilation")
/* loaded from: classes28.dex */
public final class POICompilationExperiment {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(498));
        LIZ = lazy;
        ((Number) lazy.getValue()).intValue();
        if (((Number) lazy.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        ((Number) lazy.getValue()).intValue();
    }
}
