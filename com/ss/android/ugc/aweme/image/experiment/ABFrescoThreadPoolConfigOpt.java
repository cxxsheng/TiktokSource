package com.ss.android.ugc.aweme.image.experiment;

import X.C1IV5;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;

@ABKey("fresco_thread_pool_config_opt")
/* loaded from: classes50.dex */
public final class ABFrescoThreadPoolConfigOpt {

    @Group(isDefault = true, value = "线上逻辑")
    public static final C1IV5 LIZ = new C1IV5();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(297));

    public static C1IV5 LIZ() {
        return (C1IV5) LIZIZ.getValue();
    }
}
