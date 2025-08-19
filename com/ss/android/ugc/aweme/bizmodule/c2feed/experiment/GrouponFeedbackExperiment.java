package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("groupon_feedback_long_press_action")
/* loaded from: classes17.dex */
public final class GrouponFeedbackExperiment {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(243));
        LIZ = lazy;
        boolean z2 = true;
        if (((Number) lazy.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (((Number) lazy.getValue()).intValue() != 2) {
            z2 = false;
        }
        LIZJ = z2;
    }
}
