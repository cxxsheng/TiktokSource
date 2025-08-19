package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lego_component_commit_opt")
/* loaded from: classes21.dex */
public final class LegoCommitOptExperiment {

    @Group("启用BootFinish触发延迟")
    public static final int BOOT_FINISH_DELAY_OPT = 4;
    public static final long BOOT_FINISH_DELAY_TIME = 5000;

    @Group("启用BootFinish打散")
    public static final int BOOT_FINISH_OPT = 2;

    @Group("非主线程任务异步提交")
    public static final int COMMIT_ASYNC_OPT = 128;

    @Group("启用commit优化")
    public static final int COMMIT_OPT = 1;

    @Group(isDefault = true, value = "禁用")
    public static final int DEFAULT = 0;

    @Group("启用enum对象缓存，例如：ScheduleType")
    public static final int ENABLE_ENUM_CACHE = 64;
    public static final String REPO_LEGO_COMMIT_OPT = "repo_lego_commit_opt";

    @Group("重置Lego的HandlerThread优先级")
    public static final int RESET_LEGO_HANDLER_THREAD = 32;

    @Group("任务执行线程切换反转")
    public static final int THREAD_SWITCH_REVERT = 256;
    public static final LegoCommitOptExperiment INSTANCE = new LegoCommitOptExperiment();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1152));
    public static final Lazy commitOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1149));
    public static final Lazy bootFinishOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1147));
    public static final Lazy enableEnumCache$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1150));
    public static final Lazy commitAsyncOpt$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1148));
    public static final Lazy threadSwitchRevert$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1151));

    public final boolean getBootFinishOpt() {
        return ((Boolean) bootFinishOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getCommitAsyncOpt() {
        return ((Boolean) commitAsyncOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getCommitOpt() {
        return ((Boolean) commitOpt$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableEnumCache() {
        return ((Boolean) enableEnumCache$delegate.getValue()).booleanValue();
    }

    public final boolean getThreadSwitchRevert() {
        return ((Boolean) threadSwitchRevert$delegate.getValue()).booleanValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
