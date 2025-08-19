package com.ss.android.ugc.aweme.feed.plato.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_component_ignore_sort")
/* loaded from: classes.dex */
public final class FeedComponentIgnoreSortOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedComponentIgnoreSortOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.ab.FeedComponentIgnoreSortOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FeedComponentIgnoreSortOpt.LIZ;
            boolean z = false;
            int iLIZJ = c385001UvLJ.LIZJ(0, "feed_component_ignore_sort", "com/ss/android/ugc/aweme/feed/plato/ab/FeedComponentIgnoreSortOpt", "default");
            Lazy lazy2 = FeedComponentIgnoreSortOpt.LIZ;
            if (iLIZJ == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
