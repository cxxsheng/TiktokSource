package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("ep_bytebench_extra_params")
/* loaded from: classes9.dex */
public final class EpByteBenchExtraParamsAB {

    @Group(isDefault = true, value = "Not Upload")
    public static final boolean DISABLE = false;

    @Group("Upload")
    public static final boolean ENABLED = true;
    public static final EpByteBenchExtraParamsAB INSTANCE = new EpByteBenchExtraParamsAB();

    @JvmStatic
    public static final boolean isEnabled() {
        return ABManager.getInstance().getBooleanValue(true, "ep_bytebench_extra_params", 31744, false);
    }
}
