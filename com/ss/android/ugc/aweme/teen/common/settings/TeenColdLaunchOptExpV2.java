package com.ss.android.ugc.aweme.teen.common.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey(preciseExperiment = true, value = "teen_launch_opt_v2")
/* loaded from: classes22.dex */
public final class TeenColdLaunchOptExpV2 {
    public static final TeenColdLaunchOptExpV2 INSTANCE = new TeenColdLaunchOptExpV2();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(543));

    public final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
