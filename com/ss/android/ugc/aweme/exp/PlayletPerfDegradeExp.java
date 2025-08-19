package com.ss.android.ugc.aweme.exp;

import X.C1695750u7W;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("playlet_per_opt_degrade_config")
/* loaded from: classes28.dex */
public final class PlayletPerfDegradeExp {

    @Group(isDefault = true, value = "对照组")
    public static final C1695750u7W LIZ = new C1695750u7W();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(164));

    public static C1695750u7W LIZ() {
        return (C1695750u7W) LIZIZ.getValue();
    }
}
