package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("should_hide_store_rate_window")
/* loaded from: classes36.dex */
public final class HideStoreRateExp {
    public static final HideStoreRateExp LIZ = new HideStoreRateExp();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((HideStoreRateExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.experiment.HideStoreRateExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "should_hide_store_rate_window", 31744, 0));
        }
    });
}
