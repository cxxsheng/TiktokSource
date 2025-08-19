package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("report_task_logger_experiment")
/* loaded from: classes.dex */
public final class ReportTaskLoggerExperiment {

    @Group(isDefault = true, value = "关闭")
    public static final int DEFAULT = 0;
    public static final ReportTaskLoggerExperiment INSTANCE = new ReportTaskLoggerExperiment();

    @Group("优化全开")
    public static final int OPEN = 1;

    public final boolean isOpen() {
        if (ABManager.getInstance().getIntValue(true, "report_task_logger_experiment", 31744, 0) > 0) {
            return true;
        }
        return false;
    }
}
