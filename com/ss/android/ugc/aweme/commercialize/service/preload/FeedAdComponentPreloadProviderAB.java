package com.ss.android.ugc.aweme.commercialize.service.preload;

import X.C19522411Jj;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAdComponentPreloadStage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@ABKey("feed_ad_component_preload_provider")
/* loaded from: classes35.dex */
public final class FeedAdComponentPreloadProviderAB {
    public static final C19522411Jj LIZ = new C19522411Jj(FeedAdComponentPreloadStage.STAGE_NONE, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(435));

    public static C19522411Jj LIZ(int i) {
        int i2 = i & 3;
        int i3 = (i >>> 2) & 3;
        if (i2 >= 0 && i2 < FeedAdComponentPreloadStage.values().length) {
            return new C19522411Jj(FeedAdComponentPreloadStage.values()[i2], i3);
        }
        return LIZ;
    }
}
