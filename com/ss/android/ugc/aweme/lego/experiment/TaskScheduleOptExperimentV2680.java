package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("task_schedule_opt_experiment_v2680")
/* loaded from: classes17.dex */
public final class TaskScheduleOptExperimentV2680 {
    public static final TaskScheduleOptExperimentV2680 INSTANCE = new TaskScheduleOptExperimentV2680();

    @Group(isDefault = true, value = "默认值")
    public static final ScheduleConfig DEFAULT = new ScheduleConfig();

    public final ScheduleConfig config$lego_release() {
        try {
            ABManager aBManager = ABManager.getInstance();
            ScheduleConfig scheduleConfig = DEFAULT;
            ScheduleConfig scheduleConfig2 = (ScheduleConfig) aBManager.getValueSafely(true, "task_schedule_opt_experiment_v2680", 31744, ScheduleConfig.class, scheduleConfig);
            if (scheduleConfig2 != null) {
                return scheduleConfig2;
            }
            return scheduleConfig;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.ex.tas41", "config$lego_release", "java/lang/Exception", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
