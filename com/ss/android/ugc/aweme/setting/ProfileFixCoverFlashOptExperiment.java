package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("profile_fix_cover_flash_opt")
/* loaded from: classes.dex */
public final class ProfileFixCoverFlashOptExperiment {

    @Group(isDefault = true, value = "线上")
    public static final int DEFAULT = 0;

    @Group("开启优化")
    public static final int ENABLED = 1;
    public static final ProfileFixCoverFlashOptExperiment INSTANCE = new ProfileFixCoverFlashOptExperiment();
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
        int intValue = ABManager.getInstance().getIntValue(true, "profile_fix_cover_flash_opt", 31744, 0);
        plan = intValue;
        if (intValue == 0) {
            z = false;
        }
        isOptOpened = z;
    }
}
