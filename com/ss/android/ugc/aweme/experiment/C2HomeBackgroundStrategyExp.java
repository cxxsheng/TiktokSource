package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2_home_background_strategy")
/* loaded from: classes42.dex */
public final class C2HomeBackgroundStrategyExp {

    @Group(isDefault = true, value = "不开启")
    public static final C2HomeBackgroundStrategyConfig LIZ = new C2HomeBackgroundStrategyConfig(false, false, false, new C2HomeBackgroundStrategy(60000, CollectionsKt__CollectionsJVMKt.listOf("all"), CollectionsKt__CollectionsKt.emptyList(), false, false));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(257));

    public static C2HomeBackgroundStrategyConfig LIZ() {
        return (C2HomeBackgroundStrategyConfig) LIZIZ.getValue();
    }
}
