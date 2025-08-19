package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import X.C01QB;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("nearby_c2_pre_homepage_api_config")
/* loaded from: classes.dex */
public final class NearbyC2PreHomepageApiExp {

    @Group(isDefault = true, value = "默认值")
    public static final C01QB LIZ = new C01QB(0, 0, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((NearbyC2PreHomepageApiExp$value$2) new Function0<C01QB>() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2PreHomepageApiExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01QB invoke() {
            return (C01QB) ABManager.getInstance().getValueSafely(true, "nearby_c2_pre_homepage_api_config", 31744, C01QB.class, NearbyC2PreHomepageApiExp.LIZ);
        }
    });

    public static boolean LIZ() {
        C01QB c01qb;
        Integer numLIZ;
        if (!LIZIZ() || (c01qb = (C01QB) LIZIZ.getValue()) == null || (numLIZ = c01qb.LIZ()) == null || numLIZ.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ() {
        Integer numLIZIZ;
        C01QB c01qb = (C01QB) LIZIZ.getValue();
        if (c01qb != null && (numLIZIZ = c01qb.LIZIZ()) != null && numLIZIZ.intValue() == 1) {
            return true;
        }
        return false;
    }
}
