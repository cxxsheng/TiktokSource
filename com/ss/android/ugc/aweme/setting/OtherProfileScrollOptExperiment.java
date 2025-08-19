package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("other_profile_scroll_opt_experiment")
/* loaded from: classes.dex */
public final class OtherProfileScrollOptExperiment {

    @Group(isDefault = true, value = "线上")
    public static final int DEFAULT = 0;
    public static final OtherProfileScrollOptExperiment INSTANCE = new OtherProfileScrollOptExperiment();

    @Group("开启优化")
    public static final int OPT_SLIDE = 1;
    public static final boolean isOptOpened;
    public static final int plan;

    @JvmStatic
    public static /* synthetic */ void getPlan$annotations() {
    }

    public static final int getPlan() {
        return plan;
    }

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "other_profile_scroll_opt_experiment", 31744, 0);
        plan = intValue;
        if (intValue == 0) {
            z = false;
        }
        isOptOpened = z;
    }
}
