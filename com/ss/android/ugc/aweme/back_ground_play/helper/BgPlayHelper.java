package com.ss.android.ugc.aweme.back_ground_play.helper;

import X.C1671300tU5;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class BgPlayHelper {
    public static boolean LIZ;
    public static String LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(73));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(74));

    public static boolean LIZ(Aweme aweme) {
        String aid;
        if (C1671300tU5.LIZIZ.LIZIZ() && LIZ) {
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, LIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
