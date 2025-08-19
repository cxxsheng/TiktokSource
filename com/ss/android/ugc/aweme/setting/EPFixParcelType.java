package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_fix_effect_parcel_type")
/* loaded from: classes.dex */
public final class EPFixParcelType {

    @Group("不优化")
    public static final boolean DISABLE = false;

    @Group(isDefault = true, value = "优化")
    public static final boolean ENABLED = true;
    public static final EPFixParcelType INSTANCE = new EPFixParcelType();

    @JvmStatic
    public static final boolean isEnabled() {
        return ABManager.getInstance().getBooleanValue(true, "enable_fix_effect_parcel_type", 31744, true);
    }
}
