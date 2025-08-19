package com.ss.android.ugc.aweme.pizza_impl.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

@ABKey("pizza_config_migrate_to_keva_ab")
/* loaded from: classes30.dex */
public final class PizzaConfigMigrateToKevaAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(201));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
