package com.ss.android.ugc.aweme.homepage.tab.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("bottom_tab_nita_view_opt")
/* loaded from: classes36.dex */
public final class BottomTabNitaViewOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(529));

    public static boolean LIZ() {
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }
}
