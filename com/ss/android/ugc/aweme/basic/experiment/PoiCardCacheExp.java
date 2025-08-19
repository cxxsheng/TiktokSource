package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("poi_card_cache_strategy")
/* loaded from: classes.dex */
public final class PoiCardCacheExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PoiCardCacheExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.basic.experiment.PoiCardCacheExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = ABManager.getInstance().getIntValue(true, "poi_card_cache_strategy", 31744, 0);
            CrashlyticsWrapper.log("PoiCardCacheExp", "exp : " + intValue);
            return Integer.valueOf(intValue);
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZIZ() {
        if (LIZ() != 2 && LIZ() != 3) {
            return false;
        }
        return true;
    }
}
