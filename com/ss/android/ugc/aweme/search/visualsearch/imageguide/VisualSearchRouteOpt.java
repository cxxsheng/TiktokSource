package com.ss.android.ugc.aweme.search.visualsearch.imageguide;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("visual_search_route_opt")
/* loaded from: classes20.dex */
public final class VisualSearchRouteOpt {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(953));
        LIZ = lazy;
        boolean z2 = true;
        if (((Number) lazy.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (((Number) lazy.getValue()).intValue() != 2) {
            z2 = false;
        }
        LIZJ = z2;
    }
}
