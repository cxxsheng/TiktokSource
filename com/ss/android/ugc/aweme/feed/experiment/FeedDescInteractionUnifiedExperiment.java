package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("feed_desc_interaction_unified")
/* loaded from: classes37.dex */
public final class FeedDescInteractionUnifiedExperiment {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(281));
        LIZ = lazy;
        ((Number) lazy.getValue()).intValue();
        boolean z2 = true;
        if (((Number) lazy.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (((Number) lazy.getValue()).intValue() == 0) {
            z2 = false;
        }
        LIZJ = z2;
    }
}
