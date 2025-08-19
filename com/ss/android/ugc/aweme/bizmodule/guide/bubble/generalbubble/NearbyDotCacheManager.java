package com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyDotCacheManager {
    public static NearbyGeneralBubbleStruct LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(382));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(381));

    public static Keva LIZ(NearbyPageType nearbyPageType) {
        if (nearbyPageType == NearbyPageType.TAB_NEARBY) {
            return (Keva) LIZIZ.getValue();
        }
        return (Keva) LIZJ.getValue();
    }

    public static void LIZJ(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        Integer numValueOf;
        if (nearbyGeneralBubbleStruct != null) {
            nearbyGeneralBubbleStruct.setCachedInMemory(true);
            NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct2 = LIZ;
            if (nearbyGeneralBubbleStruct2 != null) {
                numValueOf = Integer.valueOf(nearbyGeneralBubbleStruct2.getDotPriority());
            } else {
                numValueOf = null;
            }
            int iIntValue = 0;
            if (numValueOf != null) {
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct3 = LIZ;
                Intrinsics.checkNotNull(nearbyGeneralBubbleStruct3);
                if (nearbyGeneralBubbleStruct3.getDotPriority() >= nearbyGeneralBubbleStruct.getDotPriority()) {
                    NearbyGeneralDotManager nearbyGeneralDotManager = NearbyGeneralDotManager.a;
                    Integer type = nearbyGeneralBubbleStruct.getType();
                    if (type != null) {
                        iIntValue = type.intValue();
                    }
                    boolean zIsRebootDot = nearbyGeneralBubbleStruct.isRebootDot();
                    int attribute = nearbyGeneralBubbleStruct.getAttribute();
                    nearbyGeneralDotManager.getClass();
                    NearbyGeneralDotManager.LJ(iIntValue, false, "reason_have_high_priority_cache", zIsRebootDot, attribute, nearbyGeneralBubbleStruct);
                    return;
                }
            }
            NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct4 = LIZ;
            LIZ = nearbyGeneralBubbleStruct;
            if (nearbyGeneralBubbleStruct4 == null) {
                return;
            }
            NearbyGeneralDotManager nearbyGeneralDotManager2 = NearbyGeneralDotManager.a;
            Integer type2 = nearbyGeneralBubbleStruct4.getType();
            if (type2 != null) {
                iIntValue = type2.intValue();
            }
            boolean zIsRebootDot2 = nearbyGeneralBubbleStruct4.isRebootDot();
            int attribute2 = nearbyGeneralBubbleStruct4.getAttribute();
            nearbyGeneralDotManager2.getClass();
            NearbyGeneralDotManager.LJ(iIntValue, false, "reason_have_high_priority_cache", zIsRebootDot2, attribute2, nearbyGeneralBubbleStruct4);
        }
    }

    public static void LIZIZ(NearbyPageType pageType, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (nearbyGeneralBubbleStruct == null) {
            return;
        }
        LIZ(pageType).storeString("general_dot_save", GsonUtil.toJson(nearbyGeneralBubbleStruct));
    }
}
