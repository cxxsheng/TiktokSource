package com.ss.android.ugc.aweme.lancet;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.main.MainActivity;
import me.ele.lancet.base.Origin;

/* loaded from: classes.dex */
public class PerformanceLancet {
    public static Boolean isBenchmarkPerformanceExperimentEnableVal = null;
    public static int isBenchmarkPerformancePoor = -1;

    public static boolean isBenchmarkPerformanceExperimentEnable() {
        if (isBenchmarkPerformanceExperimentEnableVal == null) {
            isBenchmarkPerformanceExperimentEnableVal = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_benchmark_performance", 31744, false));
        }
        return isBenchmarkPerformanceExperimentEnableVal.booleanValue();
    }

    public static boolean isBenchmarkPerformancePoor() {
        if (isBenchmarkPerformancePoor == -1) {
            if (SettingsManager.getInstance().getBooleanValue("benchmark_poor_perf_device", false)) {
                isBenchmarkPerformancePoor = 1;
            } else {
                isBenchmarkPerformancePoor = 0;
            }
        }
        if (isBenchmarkPerformancePoor > 0) {
            return true;
        }
        return false;
    }

    public static boolean isPerformancePoor() {
        if (isBenchmarkPerformanceExperimentEnable()) {
            return isBenchmarkPerformancePoor();
        }
        return ((Boolean) Origin.call()).booleanValue();
    }

    public static boolean isPerformanceSuperPoor() {
        if (isBenchmarkPerformanceExperimentEnable()) {
            return isBenchmarkPerformancePoor();
        }
        return ((Boolean) Origin.call()).booleanValue();
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (!(activity instanceof MainActivity)) {
            Origin.callVoid();
        }
    }
}
