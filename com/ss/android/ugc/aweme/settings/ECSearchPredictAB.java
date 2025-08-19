package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("predict_ec_search")
/* loaded from: classes20.dex */
public final class ECSearchPredictAB {

    @Group("使用按压预取")
    public static final int LIZ;

    static {
        new ECSearchPredictAB();
        LIZ = 1;
    }

    @JvmStatic
    public static final boolean isOpen() {
        if (ABManager.getInstance().getIntValue(true, "predict_ec_search", 31744, 0) == LIZ) {
            return true;
        }
        return false;
    }
}
