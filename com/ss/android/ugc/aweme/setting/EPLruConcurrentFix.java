package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_lru_concurrent_fix")
/* loaded from: classes.dex */
public final class EPLruConcurrentFix {

    @Group("不优化")
    public static final boolean DISABLE = false;

    @Group(isDefault = true, value = "优化")
    public static final boolean ENABLED = true;
    public static final EPLruConcurrentFix INSTANCE = new EPLruConcurrentFix();

    @JvmStatic
    public static final boolean isEnabled() {
        return ABManager.getInstance().getBooleanValue(true, "enable_lru_concurrent_fix", 31744, true);
    }
}
