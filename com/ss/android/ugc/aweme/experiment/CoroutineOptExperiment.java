package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("coroutine_call_cost")
/* loaded from: classes.dex */
public final class CoroutineOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CoroutineOptExperiment$experimentValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.CoroutineOptExperiment$experimentValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = CoroutineOptExperiment.LIZ;
            Integer numValueOf = Integer.valueOf(c385001UvLJ.LIZJ(0, "coroutine_call_cost", "com/ss/android/ugc/aweme/experiment/CoroutineOptExperiment", "ExpGroup2"));
            numValueOf.intValue();
            return numValueOf;
        }
    });

    @Group("启动路径增加协程调用，不开启优化")
    public static final int LIZIZ = 1;

    @Group("启动路径增加协程调用，开启优化")
    public static final int LIZJ = 2;

    @Group("启动路径增加Task调用")
    public static final int LIZLLL = 3;
}
