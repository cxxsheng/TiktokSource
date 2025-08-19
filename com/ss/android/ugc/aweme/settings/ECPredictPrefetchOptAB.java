package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("predict_prefetch_opt")
/* loaded from: classes.dex */
public final class ECPredictPrefetchOptAB {

    @Group("放开使用限制")
    public static final int LIZ;

    static {
        new ECPredictPrefetchOptAB();
        LIZ = 1;
    }

    @JvmStatic
    public static final boolean isOpen() {
        if (ABManager.getInstance().getIntValue(true, "predict_prefetch_opt", 31744, 0) == LIZ) {
            return true;
        }
        return false;
    }
}
