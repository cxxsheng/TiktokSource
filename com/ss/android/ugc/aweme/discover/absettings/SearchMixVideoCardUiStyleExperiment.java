package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("video_single_card_layout_adjust_style")
/* loaded from: classes15.dex */
public final class SearchMixVideoCardUiStyleExperiment {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    static {
        boolean z;
        boolean z2;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(136));
        LIZ = lazy;
        boolean z3 = false;
        if (((Number) lazy.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (((Number) lazy.getValue()).intValue() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        if (z || z2) {
            z3 = true;
        }
        LIZLLL = z3;
    }
}
