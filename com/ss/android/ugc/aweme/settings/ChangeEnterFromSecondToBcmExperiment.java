package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("change_enter_from_second_to_bcm")
/* loaded from: classes.dex */
public final class ChangeEnterFromSecondToBcmExperiment {

    @Group("切bcm")
    public static final boolean LIZ;

    static {
        new ChangeEnterFromSecondToBcmExperiment();
        LIZ = true;
    }

    @JvmStatic
    public static final boolean isOpen() {
        if (ABManager.getInstance().getBooleanValue(true, "change_enter_from_second_to_bcm", 31744, false) == LIZ) {
            return true;
        }
        return false;
    }
}
