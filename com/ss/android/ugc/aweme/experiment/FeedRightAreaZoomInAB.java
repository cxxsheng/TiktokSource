package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("feed_right_area_zoom_in_v2")
/* loaded from: classes9.dex */
public final class FeedRightAreaZoomInAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(202));
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        if (LIZ() != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (LIZ() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        if (LIZ() == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        LIZLLL = z3;
        if (!z2 && !z3) {
            z4 = false;
        }
        LJ = z4;
    }
}
