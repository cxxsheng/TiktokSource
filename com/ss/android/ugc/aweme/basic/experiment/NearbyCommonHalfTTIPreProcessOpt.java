package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("groupon_half_screen_tti_pre_process_opt")
/* loaded from: classes17.dex */
public final class NearbyCommonHalfTTIPreProcessOpt {

    @Group(isDefault = true, value = "线上，不使用优化策略")
    public static final GrouponCommonHalfTTIPreProcessOptConfig LIZ = new GrouponCommonHalfTTIPreProcessOptConfig(false, false, false, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(161));

    public static GrouponCommonHalfTTIPreProcessOptConfig LIZ() {
        return (GrouponCommonHalfTTIPreProcessOptConfig) LIZIZ.getValue();
    }
}
