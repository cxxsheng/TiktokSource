package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("runnable_session_experiment")
/* loaded from: classes21.dex */
public final class RunnableSessionExperiment {

    @Group(isDefault = true, value = "关闭")
    public static final int DEFAULT = 0;
    public static final int KEY_ENABLE = 1;
    public static final int KEY_ENABLE_APP_SCHEDULE = 16384;
    public static final int KEY_ENABLE_FIRST_FRAME_SCHEDULE = 32768;
    public static final int KEY_ENABLE_HANDLER = 4;
    public static final int KEY_ENABLE_RECORD = 2;
    public static final int KEY_ENABLE_RUNNABLE_EXECUTE = 32;
    public static final int KEY_ENABLE_RUNNABLE_SCHEDULE_CALLABLE = 512;
    public static final int KEY_ENABLE_RUNNABLE_SCHEDULE_FIXED_DELAY = 2048;
    public static final int KEY_ENABLE_RUNNABLE_SCHEDULE_FIXED_RATE = 1024;
    public static final int KEY_ENABLE_RUNNABLE_SCHEDULE_RUNNABLE = 256;
    public static final int KEY_ENABLE_RUNNABLE_SUBMIT_CALLABLE = 128;
    public static final int KEY_ENABLE_RUNNABLE_SUBMIT_RUNNABLE = 64;
    public static final int KEY_ENABLE_SCHEDULER_SCHEDULE = 4096;
    public static final int KEY_ENABLE_TASK = 8;
    public static final int KEY_ENABLE_TASK_SCHEDULE = 16;
    public static final String REPO_RUNNABLE_SESSION_EXPERIMENT = "repo_runnable_session_experiment";
    public static final RunnableSessionExperiment INSTANCE = new RunnableSessionExperiment();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1208));
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1193));
    public static final Lazy enableRecord$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1197));
    public static final Lazy enableHandler$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1196));
    public static final Lazy enableTask$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1206));
    public static final Lazy enableTaskSchedule$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1207));
    public static final Lazy enableRunnableExecute$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1198));
    public static final Lazy enableRunnableSubmitRunnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1204));
    public static final Lazy enableRunnableSubmitCallable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1203));
    public static final Lazy enableRunnableScheduleRunnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1202));
    public static final Lazy enableRunnableScheduleCallable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1199));
    public static final Lazy enableRunnableScheduleFixedRate$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1201));
    public static final Lazy enableRunnableScheduleFixedDelay$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1200));
    public static final Lazy enableSchedulerSchedule$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1205));
    public static final Lazy enableAppSchedule$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1194));
    public static final Lazy enableFirstFrameSchedule$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1195));

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableAppSchedule() {
        return ((Boolean) enableAppSchedule$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableFirstFrameSchedule() {
        return ((Boolean) enableFirstFrameSchedule$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableHandler() {
        return ((Boolean) enableHandler$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableRecord() {
        return ((Boolean) enableRecord$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableRunnableExecute() {
        return ((Boolean) enableRunnableExecute$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableRunnableScheduleCallable() {
        return ((Boolean) enableRunnableScheduleCallable$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableRunnableScheduleFixedDelay() {
        return ((Boolean) enableRunnableScheduleFixedDelay$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableRunnableScheduleFixedRate() {
        return ((Boolean) enableRunnableScheduleFixedRate$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableRunnableScheduleRunnable() {
        return ((Boolean) enableRunnableScheduleRunnable$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableRunnableSubmitCallable() {
        return ((Boolean) enableRunnableSubmitCallable$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableRunnableSubmitRunnable() {
        return ((Boolean) enableRunnableSubmitRunnable$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableSchedulerSchedule() {
        return ((Boolean) enableSchedulerSchedule$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableTask() {
        return ((Boolean) enableTask$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableTaskSchedule() {
        return ((Boolean) enableTaskSchedule$delegate.getValue()).booleanValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    public final void updateConfig() {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return;
        }
        Keva.getRepo("ab_repo_cold_boot").storeInt(REPO_RUNNABLE_SESSION_EXPERIMENT, ABManager.getInstance().getIntValue(true, "runnable_session_experiment", 31744, 0));
    }
}
