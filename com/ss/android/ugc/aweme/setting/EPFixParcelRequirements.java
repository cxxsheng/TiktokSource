package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_fix_effect_parcel_requirements")
/* loaded from: classes.dex */
public final class EPFixParcelRequirements {

    @Group("不优化")
    public static final boolean DISABLE = false;

    @Group(isDefault = true, value = "优化")
    public static final boolean ENABLED = true;
    public static final EPFixParcelRequirements INSTANCE = new EPFixParcelRequirements();

    @JvmStatic
    public static final boolean isEnabled() {
        return ABManager.getInstance().getBooleanValue(true, "enable_fix_effect_parcel_requirements", 31744, true);
    }
}
