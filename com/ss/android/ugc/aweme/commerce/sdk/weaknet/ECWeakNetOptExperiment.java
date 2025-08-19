package com.ss.android.ugc.aweme.commerce.sdk.weaknet;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey(preciseExperiment = true, value = "ec_weak_net_switch_mobile_opt")
/* loaded from: classes.dex */
public final class ECWeakNetOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ECWeakNetOptExperiment$VALUE$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.weaknet.ECWeakNetOptExperiment$VALUE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_weak_net_switch_mobile_opt", 31744, 0));
        }
    });
}
