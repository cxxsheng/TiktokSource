package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C1691500u0f;
import X.C1692520u2J;
import X.C1694520u5X;
import X.C1697760uAl;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("playlet_auto_play_opt")
/* loaded from: classes28.dex */
public final class PlayletAutoPlayOpt {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    static {
        boolean z;
        boolean z2;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(708));
        LIZ = lazy;
        boolean z3 = true;
        if (((Number) lazy.getValue()).intValue() == 3) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (((Number) lazy.getValue()).intValue() == 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        if (((Number) lazy.getValue()).intValue() != 5) {
            z3 = false;
        }
        LIZLLL = z3;
    }

    public static boolean LIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (LIZLLL) {
            if (C1692520u2J.LIZIZ.LIZLLL(aweme)) {
                return false;
            }
            return true;
        }
        if (LIZJ) {
            if (C1697760uAl.LIZIZ.LIZIZ(aweme) || C1694520u5X.LIZIZ.LJFF(aweme) || C1691500u0f.LIZIZ.LIZ(aweme)) {
                return false;
            }
            return true;
        }
        return LIZIZ;
    }
}
