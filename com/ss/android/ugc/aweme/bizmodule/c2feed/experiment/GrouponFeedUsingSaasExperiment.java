package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import X.C970840bGJ;
import X.C975920bOV;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("life_mall_home_page_feeds_saas")
/* loaded from: classes17.dex */
public final class GrouponFeedUsingSaasExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C970840bGJ LIZ = new C970840bGJ(0, null, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(242));

    public static boolean LIZ(NearbyPageType nearbyPageType) {
        boolean z;
        boolean z2;
        Integer numLIZIZ;
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        if (GrouponFeedSaasIndependentTabExperiment.LIZIZ) {
            if (((C970840bGJ) LIZIZ.getValue()).LIZ() == 1 && C975920bOV.LIZ(nearbyPageType)) {
                return true;
            }
            return false;
        }
        Lazy lazy = LIZIZ;
        if (((C970840bGJ) lazy.getValue()).LIZ() == 1 && C975920bOV.LIZIZ(nearbyPageType)) {
            z = true;
        } else {
            z = false;
        }
        if (((C970840bGJ) lazy.getValue()).LIZ() == 1 && nearbyPageType == NearbyPageType.TAB_GROUP_BUY && (numLIZIZ = ((C970840bGJ) lazy.getValue()).LIZIZ()) != null && numLIZIZ.intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            return true;
        }
        return false;
    }
}
