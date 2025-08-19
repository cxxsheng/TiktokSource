package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import X.C781130Udo;
import X.C975920bOV;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey(preciseExperiment = true, value = "nearby_c2_feed_memory_detail_upload_param")
/* loaded from: classes17.dex */
public final class NearbyC2FeedMemoryDetailUploadExp {

    @Group(isDefault = true, value = "对照组")
    public static final C781130Udo LIZ = new C781130Udo(false, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 13, 14, 15, 16, 17, 18}), false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(275));

    public static boolean LIZ(NearbyPageType nearbyPageType) {
        if (nearbyPageType != NearbyPageType.TAB_GROUP_BUY || !C975920bOV.LIZ(nearbyPageType)) {
            return false;
        }
        return ((C781130Udo) LIZIZ.getValue()).LIZ();
    }

    public static boolean LIZIZ(NearbyPageType nearbyPageType) {
        if (LIZ(nearbyPageType) && ((C781130Udo) LIZIZ.getValue()).LIZIZ()) {
            return true;
        }
        return false;
    }
}
