package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.vcloud.vctrace.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

@ABKey("prefetch_job_experiment")
/* loaded from: classes3.dex */
public final class PrefetchJobExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(BuildConfig.VERSION_CODE));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(189));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(188));

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
