package com.ss.android.ugc.aweme.search.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_long_bar_timeout_duration")
/* loaded from: classes.dex */
public final class SearchLongBarTimeoutDurationExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchLongBarTimeoutDurationExperiment$value$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.search.experiment.SearchLongBarTimeoutDurationExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = SearchLongBarTimeoutDurationExperiment.LIZ;
            return Long.valueOf(c385001UvLJ.LIZJ(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, "search_long_bar_timeout_duration", "com/ss/android/ugc/aweme/search/experiment/SearchLongBarTimeoutDurationExperiment", "default"));
        }
    });
}
