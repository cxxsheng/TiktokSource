package com.ss.android.ugc.aweme.feed.plato.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import java.util.Arrays;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_component_perf_opt")
/* loaded from: classes45.dex */
public final class FeedComponentPerfOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(401));

    public static boolean LIZ(String str) {
        if (((Number) LIZ.getValue()).intValue() != 0) {
            Lazy lazy = FeedComponentPerfOptPageAB.LIZJ;
            if (Arrays.equals((Object[]) lazy.getValue(), FeedComponentPerfOptPageAB.LIZIZ) || ArraysKt___ArraysKt.contains((String[]) lazy.getValue(), str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(String str, IBaseListFragmentComponentFactory factory) {
        Set set;
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (!LIZ(str) || ((set = (Set) FeedComponentPerfOptBlackList.LIZ.getValue()) != null && set.contains(factory.getId()))) {
            return false;
        }
        return true;
    }
}
