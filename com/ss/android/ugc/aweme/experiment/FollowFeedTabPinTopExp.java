package com.ss.android.ugc.aweme.experiment;

import X.C408270Fss;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("follow_tab_pin_top_exp")
/* loaded from: classes28.dex */
public final class FollowFeedTabPinTopExp {
    public static final FollowFeedTabPinTopExp LIZ = new FollowFeedTabPinTopExp();

    @Group(isDefault = true, value = "对照组")
    public static final C408270Fss LIZIZ = new C408270Fss(0, 60);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(184));

    @JvmStatic
    public static final boolean LIZ() {
        LIZ.getClass();
        if (((C408270Fss) LIZJ.getValue()).LIZJ() != LIZIZ.LIZJ()) {
            return true;
        }
        return false;
    }
}
