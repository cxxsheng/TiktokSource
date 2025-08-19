package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("ep_json_optimize")
/* loaded from: classes36.dex */
public final class EpJsonOptimizeAB {
    public static final EpJsonOptimizeAB INSTANCE = new EpJsonOptimizeAB();

    @Group("TYPE_A")
    public static final int TYPE_A = 1;

    @Group("TYPE_B")
    public static final int TYPE_B = 2;

    @Group(isDefault = true, value = "TYPE_NONE")
    public static final int TYPE_NONE = 0;

    @JvmStatic
    public static final int optimizeType() {
        return ABManager.getInstance().getIntValue(true, "ep_json_optimize", 31744, 0);
    }
}
