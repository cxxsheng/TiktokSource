package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("change_nonnull_from_second_to_bcm")
/* loaded from: classes.dex */
public final class ChangeNonNullFromSecondToBcmExperiment {

    @Group("流量纠正搜索")
    public static final int LIZ;

    static {
        new ChangeNonNullFromSecondToBcmExperiment();
        LIZ = 1;
    }

    @JvmStatic
    public static final boolean isOpen() {
        if (ABManager.getInstance().getIntValue(true, "change_nonnull_from_second_to_bcm", 31744, 0) == LIZ) {
            return true;
        }
        return false;
    }
}
