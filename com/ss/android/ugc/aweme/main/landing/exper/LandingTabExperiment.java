package com.ss.android.ugc.aweme.main.landing.exper;

import X.C2256721DEl;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("general_cold_launch_landing_strategy")
/* loaded from: classes33.dex */
public final class LandingTabExperiment {

    @Group(isDefault = true, value = "对照组")
    public static final C2256721DEl[] LIZ = {new C2256721DEl()};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(414));

    public static C2256721DEl[] LIZ() {
        return (C2256721DEl[]) LIZIZ.getValue();
    }
}
