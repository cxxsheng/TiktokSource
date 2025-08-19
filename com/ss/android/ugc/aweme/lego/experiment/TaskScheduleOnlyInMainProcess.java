package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("task_schedule_only_in_main_process")
/* loaded from: classes21.dex */
public final class TaskScheduleOnlyInMainProcess {

    @Group(isDefault = true, value = "默认值")
    public static final boolean DEFAULT = false;
    public static final String REPO_TASK_SCHEDULE_ONLY_IN_MAIN_PROCESS = "repo_task_schedule_only_in_main_process";
    public static final TaskScheduleOnlyInMainProcess INSTANCE = new TaskScheduleOnlyInMainProcess();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1222));

    public final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }

    public final void updateConfig() {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeBoolean(REPO_TASK_SCHEDULE_ONLY_IN_MAIN_PROCESS, ABManager.getInstance().getBooleanValue(true, "task_schedule_only_in_main_process", 31744, false));
    }
}
