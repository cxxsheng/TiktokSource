package com.ss.android.ugc.aweme.pad_impl.experiment;

import X.C1CY9;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("large_screen_common_exp_config")
/* loaded from: classes44.dex */
public final class LargeScreenCommonExperiment {

    @Group(isDefault = true, value = "默认配置")
    public static final C1CY9 LIZ = new C1CY9(false, null, 0, 0, 0, 0, null, null, null, 0, 0, 0, null, 0, null, 0, 0, 0, 262143, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(433));

    public static C1CY9 LIZ() {
        return (C1CY9) LIZIZ.getValue();
    }
}
