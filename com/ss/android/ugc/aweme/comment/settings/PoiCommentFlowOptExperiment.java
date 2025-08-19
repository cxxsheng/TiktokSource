package com.ss.android.ugc.aweme.comment.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("comment_flow_optimization")
/* loaded from: classes2.dex */
public final class PoiCommentFlowOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(BalanceExecutionNormalLow.ID));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
