package com.ss.android.ugc.aweme.ad.feed;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("unshow_mob_config")
/* loaded from: classes16.dex */
public final class UnshowAdMobAB {

    @Group(english = "Enable", value = "开启")
    public static final UnshowAdMobABModel LIZ = new UnshowAdMobABModel();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(698));

    public static UnshowAdMobABModel LIZ() {
        return (UnshowAdMobABModel) LIZIZ.getValue();
    }
}
