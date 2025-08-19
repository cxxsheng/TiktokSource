package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("task_schedule_experiment")
/* loaded from: classes21.dex */
public final class TaskScheduleExperiment {
    public static final int APP_BACKGROUND_RESOURCE_NORMAL = 4;
    public static final int BOOT_FINISH_RESOURCE_NORMAL = 2;
    public static final int CONFIG_ERASE_ALL = 16;

    @Group(isDefault = true, value = "默认值")
    public static final int DEFAULT = 0;
    public static final int ENABLE = 1;
    public static final int IDLE_RESOURCE_NORMAL = 8;
    public static final int MASK_HIGH_THREAD_SIZE = 251658240;
    public static final int MASK_LOW_THREAD_SIZE = 65280;
    public static final int MASK_NORMAL_THREAD_SIZE = 16711680;
    public static final String REPO_TASK_SCHEDULE_EXPERIMENT = "repo_task_schedule_experiment";
    public static final TaskScheduleExperiment INSTANCE = new TaskScheduleExperiment();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1217));
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1212));
    public static final Lazy bootFinishResourceNormal$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1210));
    public static final Lazy appBackgroundResourceNormal$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1209));
    public static final Lazy idleResourceNormal$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1214));
    public static final Lazy configEraseAll$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1211));
    public static final Lazy lowThreadSize$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1215));
    public static final Lazy normalThreadSize$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1216));
    public static final Lazy highThreadSize$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1213));

    public final boolean getAppBackgroundResourceNormal() {
        return ((Boolean) appBackgroundResourceNormal$delegate.getValue()).booleanValue();
    }

    public final boolean getBootFinishResourceNormal() {
        return ((Boolean) bootFinishResourceNormal$delegate.getValue()).booleanValue();
    }

    public final boolean getConfigEraseAll() {
        return ((Boolean) configEraseAll$delegate.getValue()).booleanValue();
    }

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }

    public final int getHighThreadSize() {
        return ((Number) highThreadSize$delegate.getValue()).intValue();
    }

    public final boolean getIdleResourceNormal() {
        return ((Boolean) idleResourceNormal$delegate.getValue()).booleanValue();
    }

    public final int getLowThreadSize() {
        return ((Number) lowThreadSize$delegate.getValue()).intValue();
    }

    public final int getNormalThreadSize() {
        return ((Number) normalThreadSize$delegate.getValue()).intValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    public final void update() {
        if (ProcessRuntime.INSTANCE.checkProcess(1)) {
            Keva.getRepo("ab_repo_cold_boot").storeInt(REPO_TASK_SCHEDULE_EXPERIMENT, ABManager.getInstance().getIntValue(true, "task_schedule_experiment", 31744, 0));
        }
    }
}
