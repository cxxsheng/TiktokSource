package com.ss.android.ugc.aweme.follow.experiment;

import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public final class FollowFeedFakeRefresh {
    public static final Lazy LIZ = LIZLLL(AFLambdaS338S0000000_40.get$arr$(491));
    public static final Lazy LIZIZ = LIZLLL(AFLambdaS338S0000000_40.get$arr$(492));
    public static final Lazy LIZJ = LIZLLL(AFLambdaS338S0000000_40.get$arr$(493));
    public static final Lazy LIZLLL = LIZLLL(AFLambdaS338S0000000_40.get$arr$(484));
    public static final Lazy LJ = LIZLLL(AFLambdaS338S0000000_40.get$arr$(487));
    public static final Lazy LJFF = LIZLLL(AFLambdaS338S0000000_40.get$arr$(485));
    public static final Lazy LJI = LIZLLL(AFLambdaS338S0000000_40.get$arr$(490));
    public static final Lazy LJII = LIZLLL(AFLambdaS338S0000000_40.get$arr$(483));
    public static final Lazy LJIIIIZZ = LIZLLL(AFLambdaS338S0000000_40.get$arr$(489));
    public static final Lazy LJIIIZ = LIZLLL(AFLambdaS338S0000000_40.get$arr$(486));
    public static final Lazy LJIIJ = LIZLLL(AFLambdaS338S0000000_40.get$arr$(488));

    public static boolean LIZ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZJ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static Lazy LIZLLL(Function0 function0) {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(function0);
        if (!PlayerSettingCenter.isEnableOppLazyOpt().booleanValue()) {
            lazy.getValue();
        }
        return lazy;
    }
}
