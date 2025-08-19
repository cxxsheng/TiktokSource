package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("hp_hot_switch_in_activity_tab")
/* loaded from: classes37.dex */
public final class HotSwitchInActivityTabExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(241));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(ReportExperiment.MASK_REPORT));

    @JvmStatic
    public static final boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
