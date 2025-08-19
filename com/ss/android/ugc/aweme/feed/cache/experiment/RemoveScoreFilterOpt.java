package com.ss.android.ugc.aweme.feed.cache.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("remove_score_filter_opt")
/* loaded from: classes.dex */
public final class RemoveScoreFilterOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((RemoveScoreFilterOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.experiment.RemoveScoreFilterOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = RemoveScoreFilterOpt.LIZ;
            boolean z = false;
            if (c385001UvLJ.LIZJ(0, "remove_score_filter_opt", "com/ss/android/ugc/aweme/feed/cache/experiment/RemoveScoreFilterOpt", "default") > 0) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
