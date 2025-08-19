package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("feed_desc_expand_range")
/* loaded from: classes13.dex */
public final class FeedDescExpandRangeExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(553));
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        boolean z;
        boolean z2;
        LIZ();
        boolean z3 = true;
        if (LIZ() == 2) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (LIZ() == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        if (LIZ() == 0) {
            z3 = false;
        }
        LIZLLL = z3;
    }
}
