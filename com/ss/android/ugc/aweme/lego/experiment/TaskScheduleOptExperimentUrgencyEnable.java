package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("task_schedule_opt_experiment_urgency_enable")
/* loaded from: classes21.dex */
public final class TaskScheduleOptExperimentUrgencyEnable {

    @Group(isDefault = true, value = "默认值")
    public static final boolean DEFAULT = false;
    public static final String REPO_SCHEDULE_OPT_URGENCY_ENABLE = "repo_schedule_opt_urgency_enable";
    public static final TaskScheduleOptExperimentUrgencyEnable INSTANCE = new TaskScheduleOptExperimentUrgencyEnable();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1223));

    public final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }

    public final void update() {
        if (ProcessRuntime.INSTANCE.checkProcess(1)) {
            Keva.getRepo("ab_repo_cold_boot").storeBoolean(REPO_SCHEDULE_OPT_URGENCY_ENABLE, ABManager.getInstance().getBooleanValue(true, "task_schedule_opt_experiment_urgency_enable", 31744, false));
        }
    }
}
