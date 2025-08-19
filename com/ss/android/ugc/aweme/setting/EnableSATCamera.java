package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_sat_camera")
/* loaded from: classes.dex */
public final class EnableSATCamera {
    public static final EnableSATCamera INSTANCE = new EnableSATCamera();

    @Group(isDefault = true, value = "false 不开启")
    public static final boolean OPTIOIN_FALSE = false;

    @Group("true 开启SATCamera，")
    public static final boolean OPTIOIN_TRUE = true;

    @JvmStatic
    public static final boolean getValue() {
        return ABManager.getInstance().getBooleanValue(true, "enable_sat_camera", 31744, false);
    }
}
