package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import X.C2070207x3;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("nearby_c2_feed_slide_boost_cpu")
/* loaded from: classes45.dex */
public final class NearbyC2FeedSlideBoostCpuExp {

    @Group(isDefault = true, value = "disable")
    public static final C2070207x3 LIZ = new C2070207x3(false, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(191));

    public static boolean LIZ() {
        Lazy lazy = LIZIZ;
        if (((C2070207x3) lazy.getValue()).LIZIZ() && ((C2070207x3) lazy.getValue()).LIZ() > 0) {
            return true;
        }
        return false;
    }
}
