package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_ep_algorithm_model_name_mapping")
/* loaded from: classes.dex */
public final class EpModelNameMappingAB {

    @Group(isDefault = true, value = "Not_Mapping")
    public static final boolean DISABLE = false;

    @Group("Mapping")
    public static final boolean ENABLED = true;
    public static final EpModelNameMappingAB INSTANCE = new EpModelNameMappingAB();

    @JvmStatic
    public static final boolean isEnabled() {
        return ABManager.getInstance().getBooleanValue(true, "enable_ep_algorithm_model_name_mapping", 31744, false);
    }
}
