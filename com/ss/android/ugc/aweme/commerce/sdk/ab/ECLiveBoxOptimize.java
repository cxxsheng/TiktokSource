package com.ss.android.ugc.aweme.commerce.sdk.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ec_mall_live_card_optimize")
/* loaded from: classes7.dex */
public final class ECLiveBoxOptimize {
    public static final ECLiveBoxOptimize LIZ = new ECLiveBoxOptimize();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ECLiveBoxOptimize$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.ab.ECLiveBoxOptimize$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_mall_live_card_optimize", 31744, 1));
        }
    });
}
