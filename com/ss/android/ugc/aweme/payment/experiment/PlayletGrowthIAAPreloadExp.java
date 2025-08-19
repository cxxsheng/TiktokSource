package com.ss.android.ugc.aweme.payment.experiment;

import X.C2237451Cay;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("playlet_growth_iaa_preload_config")
/* loaded from: classes44.dex */
public final class PlayletGrowthIAAPreloadExp {

    @Group(isDefault = true, value = "对照组")
    public static final C2237451Cay LIZ = new C2237451Cay();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(457));

    public static C2237451Cay LIZ() {
        return (C2237451Cay) LIZIZ.getValue();
    }
}
