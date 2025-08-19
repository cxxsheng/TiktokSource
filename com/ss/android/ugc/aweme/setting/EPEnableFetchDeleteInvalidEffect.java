package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_ck_fetch_delete_invalid_effect")
/* loaded from: classes.dex */
public final class EPEnableFetchDeleteInvalidEffect {

    @Group(isDefault = true, value = "不优化")
    public static final boolean DISABLE = false;

    @Group("优化")
    public static final boolean ENABLED = true;
    public static final EPEnableFetchDeleteInvalidEffect INSTANCE = new EPEnableFetchDeleteInvalidEffect();

    @JvmStatic
    public static final boolean isEnabled() {
        return ABManager.getInstance().getBooleanValue(true, "enable_ck_fetch_delete_invalid_effect", 31744, false);
    }
}
