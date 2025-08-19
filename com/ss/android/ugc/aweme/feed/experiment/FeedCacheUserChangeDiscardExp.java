package com.ss.android.ugc.aweme.feed.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_cache_user_change_discard")
/* loaded from: classes.dex */
public final class FeedCacheUserChangeDiscardExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedCacheUserChangeDiscardExp$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedCacheUserChangeDiscardExp$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FeedCacheUserChangeDiscardExp.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("feed_cache_user_change_discard", "com/ss/android/ugc/aweme/feed/experiment/FeedCacheUserChangeDiscardExp", "default", true));
        }
    });
}
