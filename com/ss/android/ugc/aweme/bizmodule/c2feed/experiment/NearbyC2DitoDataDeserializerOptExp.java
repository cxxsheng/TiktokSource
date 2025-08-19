package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import X.C284450Aye;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("nearby_c2_dito_data_deserializer_opt")
/* loaded from: classes17.dex */
public final class NearbyC2DitoDataDeserializerOptExp {

    @Group(isDefault = true, value = "对照组")
    public static final C284450Aye LIZ = new C284450Aye(0, 0, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(258));

    public static boolean LIZ(NearbyPageType nearbyPageType) {
        if ((nearbyPageType != NearbyPageType.TAB_GROUP_BUY && nearbyPageType != NearbyPageType.PAGE_GROUP_BUY) || ((C284450Aye) LIZIZ.getValue()).LIZ() != 1) {
            return false;
        }
        return true;
    }
}
