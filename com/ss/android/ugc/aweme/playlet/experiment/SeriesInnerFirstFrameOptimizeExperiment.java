package com.ss.android.ugc.aweme.playlet.experiment;

import X.C817540VvR;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

@ABKey("series_inner_first_frame_opt_exp")
/* loaded from: classes12.dex */
public final class SeriesInnerFirstFrameOptimizeExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C817540VvR LIZ = new C817540VvR(false, false, false, 0, false, false, false, false, false, false, false, false, false, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(769));

    public static C817540VvR LIZ() {
        return (C817540VvR) LIZIZ.getValue();
    }

    public static boolean LIZIZ(String str) {
        if (Intrinsics.areEqual(str, "playlet") && LIZ().LJI()) {
            return false;
        }
        return true;
    }
}
