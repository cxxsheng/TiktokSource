package com.ss.android.ugc.aweme.feed.cache.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_cache_frequency_control")
/* loaded from: classes.dex */
public final class RequestFrequencyControlAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((RequestFrequencyControlAB$sValue$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.cache.experiment.RequestFrequencyControlAB$sValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = RequestFrequencyControlAB.LIZ;
            return c385001UvLJ.LJFF("feed_cache_frequency_control", "com/ss/android/ugc/aweme/feed/cache/experiment/RequestFrequencyControlAB", "", "default");
        }
    });
}
