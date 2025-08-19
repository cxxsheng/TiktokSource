package com.ss.android.ugc.aweme.feed.danmaku.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("danmaku_line_count_research")
/* loaded from: classes14.dex */
public final class DanmakuLineCountResearchAB {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS318S0000000_20.get$arr$(270));
        LIZ = lazy;
        boolean z2 = false;
        if (((Number) lazy.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (((Number) lazy.getValue()).intValue() == 2) {
            z2 = true;
        }
        LIZJ = z2;
    }

    public static int LIZ(int i, boolean z, boolean z2) {
        if (!z2) {
            return i;
        }
        boolean z3 = LIZIZ;
        if (!z3 && !LIZJ) {
            return i;
        }
        if (z3 || z) {
            return 4;
        }
        return 3;
    }
}
