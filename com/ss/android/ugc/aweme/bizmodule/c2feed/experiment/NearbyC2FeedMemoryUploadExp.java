package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey(preciseExperiment = true, value = "nearby_c2_feed_memory_upload")
/* loaded from: classes17.dex */
public final class NearbyC2FeedMemoryUploadExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(276));

    public static boolean LIZ(NearbyPageType nearbyPageType) {
        if (nearbyPageType != NearbyPageType.TAB_GROUP_BUY) {
            return false;
        }
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            return false;
        }
        return true;
    }
}
