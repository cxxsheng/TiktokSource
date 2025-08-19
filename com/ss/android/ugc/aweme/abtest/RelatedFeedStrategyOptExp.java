package com.ss.android.ugc.aweme.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@ABKey("medium_related_use_sort_cache")
/* loaded from: classes35.dex */
public final class RelatedFeedStrategyOptExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(323));

    public static boolean LIZ() {
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).intValue() != 2 && ((Number) lazy.getValue()).intValue() != 3) {
            return false;
        }
        return true;
    }
}
