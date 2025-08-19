package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_fix_effect_parcel_model")
/* loaded from: classes.dex */
public final class EPFixParcelModel {

    @Group("不优化")
    public static final boolean DISABLE = false;

    @Group(isDefault = true, value = "优化")
    public static final boolean ENABLED = true;
    public static final EPFixParcelModel INSTANCE = new EPFixParcelModel();

    @JvmStatic
    public static final boolean isEnabled() {
        return ABManager.getInstance().getBooleanValue(true, "enable_fix_effect_parcel_model", 31744, true);
    }
}
