package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import X.C984830bcs;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey(preciseExperiment = true, value = "nearby_c2_feed_lynx_view_holder_release_opt")
/* loaded from: classes17.dex */
public final class NearbyC2FeedLynxHolderReleaseExp {

    @Group(isDefault = true, value = "对照组")
    public static final C984830bcs LIZ = new C984830bcs(0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(269));

    public static boolean LIZ(NearbyPageType nearbyPageType) {
        if (nearbyPageType != NearbyPageType.TAB_GROUP_BUY) {
            return false;
        }
        Lazy lazy = LIZIZ;
        if (((C984830bcs) lazy.getValue()).LIZJ() != 1 && ((C984830bcs) lazy.getValue()).LIZJ() != 2) {
            return false;
        }
        return true;
    }
}
