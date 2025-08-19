package com.ss.android.ugc.aweme.live.experiment;

import X.C914420ZnJ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("live_inner_feed_more_left_entrance_experiment")
/* loaded from: classes16.dex */
public final class LiveInnerFeedMoreLeftEntranceExperiment {

    @Group(isDefault = true, value = "默认")
    public static final C914420ZnJ LIZ = new C914420ZnJ();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(910));

    public static C914420ZnJ LIZ() {
        return (C914420ZnJ) LIZIZ.getValue();
    }
}
