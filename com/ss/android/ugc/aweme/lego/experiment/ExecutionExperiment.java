package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.lego.business.execution.BalanceExecutionHelper;
import com.ss.android.ugc.nimbleworker.scheduler.config.SchedulerDynamic;

/* loaded from: classes21.dex */
public final class ExecutionExperiment {
    public static final ExecutionExperiment INSTANCE = new ExecutionExperiment();

    public final ExecutionValue parseExecution(long j) {
        SchedulerDynamic schedulerDynamic;
        int i;
        long j2 = j % ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        if (j2 == 0) {
            j2 = -1;
        } else if (j2 == 9999) {
            j2 = 0;
        }
        long j3 = j / ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        int i2 = (int) (j3 % ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        if (i2 > 0) {
            schedulerDynamic = BalanceExecutionHelper.INSTANCE.getSchedulerDynamic(String.valueOf(i2));
            if (schedulerDynamic == null) {
                return null;
            }
        } else {
            schedulerDynamic = null;
        }
        long j4 = j3 / ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        long j5 = j4 % 100;
        long j6 = (j4 % 1000000) - j5;
        if (j5 == 0) {
            i = -2;
        } else if (j5 == 98) {
            i = -1;
        } else if (j5 == 99) {
            i = 0;
        } else {
            i = (int) j5;
        }
        long j7 = (j4 / 1000000) % ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        if (j7 == 0) {
            j7 = -1;
        } else if (j7 == 9999) {
            j7 = 0;
        }
        return new ExecutionValue(schedulerDynamic, j2, j7, i, j6);
    }
}
