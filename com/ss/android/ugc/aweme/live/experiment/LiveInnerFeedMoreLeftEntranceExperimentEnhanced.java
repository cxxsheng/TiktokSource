package com.ss.android.ugc.aweme.live.experiment;

import X.C920260Zwj;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("live_inner_feed_more_left_entrance_experiment_enhanced")
/* loaded from: classes16.dex */
public final class LiveInnerFeedMoreLeftEntranceExperimentEnhanced {

    @Group(isDefault = true, value = "默认")
    public static final C920260Zwj LIZ = new C920260Zwj();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(911));

    public static C920260Zwj LIZ() {
        return (C920260Zwj) LIZIZ.getValue();
    }
}
