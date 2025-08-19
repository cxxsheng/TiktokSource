package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

@ABKey("dux_rubostness")
/* loaded from: classes47.dex */
public final class DuxRobustnessExperiment {

    @Group(isDefault = true, value = "默认配置")
    public static final DuxRobustnessConfig LIZ = new DuxRobustnessConfig(false, false, false, false, false, false, false, false, false, true, true, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(318));
}
