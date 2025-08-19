package com.ss.android.ugc.aweme.experiment;

import X.C2319031FjG;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_cache_qps_opt_ab")
/* loaded from: classes.dex */
public final class FeedCacheQPSOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedCacheQPSOptAB$sValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.FeedCacheQPSOptAB$sValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue;
            if (C2319031FjG.LJ()) {
                intValue = 3;
            } else {
                intValue = ABManager.getInstance().getIntValue(true, "feed_cache_qps_opt_ab", 31744, 0);
            }
            return Integer.valueOf(intValue);
        }
    });
}
