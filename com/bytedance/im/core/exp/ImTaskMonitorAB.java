package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.ImTaskMonitorConfig;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ImTaskMonitorAB {
    static {
        new ImTaskMonitorAB();
    }

    @JvmStatic
    public static final ImTaskMonitorConfig LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        ImTaskMonitorConfig imTaskMonitorConfig = new ImTaskMonitorConfig(false, false, 0.0d, true);
        aBSettingsManager.getClass();
        return (ImTaskMonitorConfig) ABSettingsManager.LIZLLL(context, "im_task_monitor", imTaskMonitorConfig, false);
    }
}
