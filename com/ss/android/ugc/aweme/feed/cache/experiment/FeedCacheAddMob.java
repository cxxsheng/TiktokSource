package com.ss.android.ugc.aweme.feed.cache.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_cache_add_mob")
/* loaded from: classes.dex */
public final class FeedCacheAddMob {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedCacheAddMob$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheAddMob$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FeedCacheAddMob.LIZ;
            boolean z = true;
            if (c385001UvLJ.LIZJ(1, "feed_cache_add_mob", "com/ss/android/ugc/aweme/feed/cache/experiment/FeedCacheAddMob", "default") <= 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
