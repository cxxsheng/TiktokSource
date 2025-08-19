package com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme;

import X.C779480Ub9;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@ABKey("aweme_cache_optimize_experiment")
/* loaded from: classes38.dex */
public final class AwemePreloadMemoryOptExperiment {

    @Group(isDefault = true, value = "默认")
    public static final C779480Ub9 LIZ = new C779480Ub9(false, 10, 60000);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(161));

    public static C779480Ub9 LIZ() {
        return (C779480Ub9) LIZIZ.getValue();
    }
}
