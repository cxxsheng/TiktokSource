package com.ss.android.ugc.aweme.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.SeriesInteractive;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("playlet_out_desc_card")
/* loaded from: classes12.dex */
public final class PlayletOutDescExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(215));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(214));

    public static boolean LIZ(Aweme aweme) {
        SeriesStructV2 seriesStructV2;
        SeriesInteractive seriesInteractive;
        if (aweme == null || !aweme.isSeriesAweme() || !((Boolean) LIZIZ.getValue()).booleanValue() || ((seriesStructV2 = aweme.seriesInfo) != null && (seriesInteractive = seriesStructV2.seriesInteractive) != null && seriesInteractive.enableConfig)) {
            return false;
        }
        return true;
    }
}
