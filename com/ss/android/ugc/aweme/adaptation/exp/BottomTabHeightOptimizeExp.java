package com.ss.android.ugc.aweme.adaptation.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("bottom_tab_height")
/* loaded from: classes36.dex */
public final class BottomTabHeightOptimizeExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(135));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZIZ() {
        if (LIZ() != 58) {
            return true;
        }
        return false;
    }
}
