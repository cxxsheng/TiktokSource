package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lego_execution_cpu_scheduler_low")
/* loaded from: classes21.dex */
public final class ExecutionCpuSchedulerLow implements ExecutionValueProvider {

    @Group(isDefault = true, value = "默认值")
    public static final long DEFAULT = 0;
    public static final ExecutionCpuSchedulerLow INSTANCE = new ExecutionCpuSchedulerLow();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1030));

    private final ExecutionValue getValue() {
        return (ExecutionValue) value$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
    public ExecutionValue value() {
        int result = PScoreCpuMonitorForTaskDegrade.INSTANCE.getResult();
        if (result < 0) {
            return INSTANCE.getValue();
        }
        if (result > 0) {
            return ExecutionCpuSchedulerLowPScore.INSTANCE.value();
        }
        return null;
    }
}
