package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("feed_desc_hot_area_expand")
/* loaded from: classes18.dex */
public final class FeedDescHotAreaExpandExperiment {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(374));
        LIZ = lazy;
        if (((Number) lazy.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }
}
