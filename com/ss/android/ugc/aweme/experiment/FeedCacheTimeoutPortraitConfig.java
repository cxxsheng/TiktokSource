package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_cache_timeout_portrait_config")
/* loaded from: classes.dex */
public final class FeedCacheTimeoutPortraitConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedCacheTimeoutPortraitConfig$config$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.FeedCacheTimeoutPortraitConfig$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "feed_cache_timeout_portrait_config", 31744, "");
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedCacheTimeoutPortraitConfig$repo$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.experiment.FeedCacheTimeoutPortraitConfig$repo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("feed_cache_timeout_portrait_config");
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((FeedCacheTimeoutPortraitConfig$portrait$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.FeedCacheTimeoutPortraitConfig$portrait$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(((Keva) FeedCacheTimeoutPortraitConfig.LIZIZ.getValue()).getInt("portrait", -1));
        }
    });
}
