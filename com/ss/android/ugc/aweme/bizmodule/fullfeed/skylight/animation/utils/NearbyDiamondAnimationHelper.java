package com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.animation.utils;

import X.C01IL;
import X.C1002590c5W;
import X.C972830bJW;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyDiamondAnimationHelper {
    public static final Map<Integer, List<C01IL>> LIZ = new LinkedHashMap();
    public static final C972830bJW<NearbyDiamondAnimationHelper> LIZIZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(172));

    public NearbyDiamondAnimationHelper(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1002590c5W.LIZJ(pageType, "nearby_diamond_animation");
    }
}
