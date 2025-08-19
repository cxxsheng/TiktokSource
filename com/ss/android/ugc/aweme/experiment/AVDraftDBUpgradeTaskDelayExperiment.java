package com.ss.android.ugc.aweme.experiment;

import X.C2319031FjG;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("av_draf_db_task_delay_enable")
/* loaded from: classes.dex */
public final class AVDraftDBUpgradeTaskDelayExperiment {
    static {
        new AVDraftDBUpgradeTaskDelayExperiment();
    }

    @JvmStatic
    public static final boolean isEnable() {
        if (C2319031FjG.LJ()) {
            return true;
        }
        return ABManager.getInstance().getBooleanValue(true, "av_draf_db_task_delay_enable", 31744, false);
    }
}
