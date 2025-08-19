package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("front_fetch_feed_cache")
/* loaded from: classes.dex */
public final class FrontFetchFeedCacheAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FrontFetchFeedCacheAB$sValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.FrontFetchFeedCacheAB$sValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "front_fetch_feed_cache", 31744, -1));
        }
    });
}
