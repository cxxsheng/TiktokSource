package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

@ABKey("search_dynamic_map_opt")
/* loaded from: classes4.dex */
public final class SearchDynamicMapOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(453));

    public static boolean LIZ() {
        if ((((Number) LIZ.getValue()).intValue() & 1) == 1) {
            return true;
        }
        return false;
    }
}
