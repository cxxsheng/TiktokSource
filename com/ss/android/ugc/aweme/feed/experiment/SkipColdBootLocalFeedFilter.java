package com.ss.android.ugc.aweme.feed.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("skip_cold_boot_local_feed_filter")
/* loaded from: classes.dex */
public final class SkipColdBootLocalFeedFilter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SkipColdBootLocalFeedFilter$skipColdBootLocalFeedFilter$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.SkipColdBootLocalFeedFilter$skipColdBootLocalFeedFilter$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = SkipColdBootLocalFeedFilter.LIZ;
            boolean z = false;
            int iLIZJ = c385001UvLJ.LIZJ(0, "skip_cold_boot_local_feed_filter", "com/ss/android/ugc/aweme/feed/experiment/SkipColdBootLocalFeedFilter", "default");
            Lazy lazy2 = SkipColdBootLocalFeedFilter.LIZ;
            if (iLIZJ > 0) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
