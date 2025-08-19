package com.ss.android.ugc.aweme.exp;

import X.C1695960u7r;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("playlet_per_opt_config")
/* loaded from: classes28.dex */
public final class PlayletPerfExp {

    @Group(isDefault = true, value = "对照组")
    public static final C1695960u7r LIZ = new C1695960u7r();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(165));

    public static C1695960u7r LIZ() {
        return (C1695960u7r) LIZIZ.getValue();
    }
}
