package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lego_cpu_monitor_experiment_p_score")
/* loaded from: classes21.dex */
public final class CpuMonitorExperimentPScore {

    @Group(isDefault = true, value = "默认值")
    public static final long DEFAULT = 0;
    public static final String REPO_LEGO_CPU_MONITOR_EXPERIMENT_P_SCORE = "repo_lego_cpu_monitor_experiment_p_score";
    public static final CpuMonitorExperimentPScore INSTANCE = new CpuMonitorExperimentPScore();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1001));

    public final long getValue$lego_release() {
        return ((Number) value$delegate.getValue()).longValue();
    }
}
