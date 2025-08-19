package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("async_query_cache_thread_safe_opt")
/* loaded from: classes.dex */
public final class AsyncQueryCacheThreadSafeOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AsyncQueryCacheThreadSafeOpt$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.AsyncQueryCacheThreadSafeOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AsyncQueryCacheThreadSafeOpt.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("async_query_cache_thread_safe_opt", "com/ss/android/ugc/aweme/experiment/AsyncQueryCacheThreadSafeOpt", "ExpGroup1", false));
        }
    });
}
