package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import X.C982580bZF;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("nearby_lynx_image_memory_preload")
/* loaded from: classes17.dex */
public final class NearbyLynxImageMemoryPreloadExp {
    public static final NearbyLynxImageMemoryPreloadExp LIZ = new NearbyLynxImageMemoryPreloadExp();

    @Group(isDefault = true, value = "线上，不使用优化策略")
    public static final C982580bZF LIZIZ = new C982580bZF(0, 1, 0, null, null);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(313));

    public static C982580bZF LIZIZ() {
        return (C982580bZF) LIZJ.getValue();
    }

    public static boolean LIZ() {
        Integer numLIZ = LIZIZ().LIZ();
        if (numLIZ != null && numLIZ.intValue() == 1) {
            return true;
        }
        return false;
    }
}
