package com.ss.android.ugc.aweme.commerce.sdk.preload;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("shop_anchor_preload_frequency_limit")
/* loaded from: classes35.dex */
public final class ShopAnchorPreloadFrequencyLimitExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ShopAnchorPreloadFrequencyLimitExp$limitFrequency$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.preload.ShopAnchorPreloadFrequencyLimitExp$limitFrequency$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "shop_anchor_preload_frequency_limit", 31744, -1));
        }
    });
}
