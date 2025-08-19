package com.ss.android.ugc.aweme.exp;

import X.C1692420u29;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("playlet_inner_fps_opt_exp")
/* loaded from: classes28.dex */
public final class PlayletInnerFpsOptExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C1692420u29 LIZ = new C1692420u29(false, false, false, 50, false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(162));

    public static long LIZ() {
        return LIZIZ().LIZLLL();
    }

    public static C1692420u29 LIZIZ() {
        return (C1692420u29) LIZIZ.getValue();
    }
}
