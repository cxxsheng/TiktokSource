package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.business.dynamic.SessionStrategyImpl;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@ABKey("task_schedule_normal_high_type_0_session_strategy")
/* loaded from: classes21.dex */
public final class TaskScheduleNormalHighType0SessionStrategy {

    @Group(isDefault = true, value = "默认值")
    public static final SessionStrategy DEFAULT = null;
    public static final String NAME_PREFIX = "schedule_normal_high_type_0";
    public static final TaskScheduleNormalHighType0SessionStrategy INSTANCE = new TaskScheduleNormalHighType0SessionStrategy();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1219));

    public final SessionStrategyImpl getValue() {
        return (SessionStrategyImpl) value$delegate.getValue();
    }

    private final SessionStrategy config() {
        try {
            ABManager aBManager = ABManager.getInstance();
            SessionStrategy sessionStrategy = DEFAULT;
            SessionStrategy sessionStrategy2 = (SessionStrategy) aBManager.getValueSafely(true, "task_schedule_normal_high_type_0_session_strategy", 31744, SessionStrategy.class, sessionStrategy);
            if (sessionStrategy2 != null) {
                return sessionStrategy2;
            }
            return sessionStrategy;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.ex.tas35", "con", "java/lang/Exception", ProfileManager.VERSION);
            return DEFAULT;
        }
    }

    public final void update() {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return;
        }
        TaskScheduleOptExperiment taskScheduleOptExperiment = TaskScheduleOptExperiment.INSTANCE;
        Keva repo = Keva.getRepo("ab_repo_cold_boot");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        taskScheduleOptExperiment.updateSessionStrategy(repo, NAME_PREFIX, config());
    }
}
