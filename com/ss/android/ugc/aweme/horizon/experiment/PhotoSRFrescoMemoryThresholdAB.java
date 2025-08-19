package com.ss.android.ugc.aweme.horizon.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("AWESRFrescoMemoryThreshold")
/* loaded from: classes28.dex */
public final class PhotoSRFrescoMemoryThresholdAB {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(440));
        LIZ = lazy;
        if (((Number) lazy.getValue()).floatValue() > 0.0f && ((Number) lazy.getValue()).floatValue() <= 1.0f) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }
}
