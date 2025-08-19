package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_ep_ignore_model_lru_version")
/* loaded from: classes.dex */
public final class EpIgnoreModelLruVersion {

    @Group(isDefault = true, value = "Not_ignore")
    public static final boolean DISABLE = false;

    @Group("Ignore")
    public static final boolean ENABLED = true;
    public static final EpIgnoreModelLruVersion INSTANCE = new EpIgnoreModelLruVersion();

    @JvmStatic
    public static final boolean isEnabled() {
        return ABManager.getInstance().getBooleanValue(true, "enable_ep_ignore_model_lru_version", 31744, false);
    }
}
