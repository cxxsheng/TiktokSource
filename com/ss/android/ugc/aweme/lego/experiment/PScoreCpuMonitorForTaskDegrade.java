package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("p_score_cpu_monitor_for_task_degrade")
/* loaded from: classes21.dex */
public final class PScoreCpuMonitorForTaskDegrade {

    @Group(isDefault = true, value = "默认值")
    public static final int DEFAULT = 0;
    public static final String REPO_P_SCORE_CPU_MONITOR_FOR_TASK_DEGRADE = "repo_p_score_cpu_monitor_for_task_degrade";
    public static final PScoreCpuMonitorForTaskDegrade INSTANCE = new PScoreCpuMonitorForTaskDegrade();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1162));
    public static final Lazy result$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1161));

    public final int getResult() {
        return ((Number) result$delegate.getValue()).intValue();
    }

    public final PScore getValue() {
        return (PScore) value$delegate.getValue();
    }

    public final void update() {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeInt(REPO_P_SCORE_CPU_MONITOR_FOR_TASK_DEGRADE, ABManager.getInstance().getIntValue(true, "p_score_cpu_monitor_for_task_degrade", 31744, 0));
    }
}
