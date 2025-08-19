package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("dlite_feed_cache_play_intercept_opt")
/* loaded from: classes.dex */
public final class DLiteSplashInterceptFeedCachePlayOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DLiteSplashInterceptFeedCachePlayOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.DLiteSplashInterceptFeedCachePlayOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = DLiteSplashInterceptFeedCachePlayOpt.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("dlite_feed_cache_play_intercept_opt", "com/ss/android/ugc/aweme/experiment/DLiteSplashInterceptFeedCachePlayOpt", "default", false));
        }
    });
}
