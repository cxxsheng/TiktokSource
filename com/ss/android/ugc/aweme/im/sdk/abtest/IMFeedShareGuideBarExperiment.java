package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1D97;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("im_feed_share_guide_bar_exp")
/* loaded from: classes44.dex */
public final class IMFeedShareGuideBarExperiment {

    @Group(isDefault = true, value = "线上")
    public static final C1D97 LIZ = new C1D97(false, 2, 3.0d, 4, 3, 12, -1.0d, false, true, false, false, CollectionsKt__CollectionsKt.mutableListOf(1, 2, -1), false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(244));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(243));

    public static C1D97 LIZIZ() {
        return (C1D97) LIZIZ.getValue();
    }

    public static boolean LIZLLL() {
        if (LIZIZ().LJIIIZ() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZ() {
        if (LIZIZ().LIZJ() && !IMInternalProxy.get().isImReduction()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (LIZIZ().LJIIIZ() != 2 && LIZIZ().LJIIIZ() != 3) {
            return false;
        }
        return true;
    }
}
