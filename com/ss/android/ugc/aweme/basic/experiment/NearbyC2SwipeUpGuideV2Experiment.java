package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("nearby_c2_swipe_up_guide_v2")
/* loaded from: classes17.dex */
public final class NearbyC2SwipeUpGuideV2Experiment {
    public static final NearbyC2SwipeUpGuideV2Experiment LIZ = new NearbyC2SwipeUpGuideV2Experiment();

    @Group(isDefault = true)
    public static final NearbyC2SwipeUpGestureConfig LIZIZ = new NearbyC2SwipeUpGestureConfig(0, 3, 5, 14, "上滑查看更多内容");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(157));
    public static final boolean LIZLLL;
    public static final boolean LJ;

    public static NearbyC2SwipeUpGestureConfig LIZ() {
        return (NearbyC2SwipeUpGestureConfig) LIZJ.getValue();
    }

    static {
        boolean z;
        boolean z2 = false;
        if (LIZ().getType() > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZLLL = z;
        LIZ().getType();
        if (LIZ().getType() == 2) {
            z2 = true;
        }
        LJ = z2;
    }
}
