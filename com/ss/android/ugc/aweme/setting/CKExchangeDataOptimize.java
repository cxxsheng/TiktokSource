package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_ck_data_wrap_optimize")
/* loaded from: classes.dex */
public final class CKExchangeDataOptimize {

    @Group(isDefault = true, value = "不优化")
    public static final boolean DISABLE = false;

    @Group("优化")
    public static final boolean ENABLED = true;
    public static final CKExchangeDataOptimize INSTANCE = new CKExchangeDataOptimize();

    @JvmStatic
    public static final boolean isEnabled() {
        return ABManager.getInstance().getBooleanValue(true, "enable_ck_data_wrap_optimize", 31744, false);
    }
}
