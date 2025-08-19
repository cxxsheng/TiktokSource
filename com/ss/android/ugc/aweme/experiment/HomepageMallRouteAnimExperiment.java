package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("homepage_mall_route_anim")
/* loaded from: classes12.dex */
public final class HomepageMallRouteAnimExperiment {
    public static final HomepageMallRouteAnimExperiment LIZ = new HomepageMallRouteAnimExperiment();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(234));

    @JvmStatic
    public static final boolean isOpen() {
        LIZ.getClass();
        if (((Number) LIZIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
