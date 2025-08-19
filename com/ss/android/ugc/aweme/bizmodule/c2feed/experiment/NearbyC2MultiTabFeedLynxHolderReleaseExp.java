package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import X.C981430bXO;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey(preciseExperiment = true, value = "nearby_c2_feed_multi_tab_lynx_view_holder_release_opt")
/* loaded from: classes17.dex */
public final class NearbyC2MultiTabFeedLynxHolderReleaseExp {

    @Group(isDefault = true, value = "对照组")
    public static final C981430bXO LIZ = new C981430bXO(0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(295));

    public static boolean LIZ(NearbyPageType nearbyPageType) {
        if (nearbyPageType != NearbyPageType.TAB_GROUP_BUY) {
            return false;
        }
        Lazy lazy = LIZIZ;
        if (((C981430bXO) lazy.getValue()).LIZIZ() != 1 && ((C981430bXO) lazy.getValue()).LIZIZ() != 2) {
            return false;
        }
        return true;
    }
}
