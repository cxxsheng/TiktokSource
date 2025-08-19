package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_native_text_upgrade")
/* loaded from: classes.dex */
public final class EnableNativeTextUpgrade {

    @Group("不开启")
    public static final boolean DEFAULT = false;

    @Group(isDefault = true, value = "开启")
    public static final boolean ENABLE = true;
    public static final EnableNativeTextUpgrade INSTANCE = new EnableNativeTextUpgrade();

    @JvmStatic
    public static final boolean enable() {
        if (EnableInfiniNativeText.getEnable() && ABManager.getInstance().getBooleanValue(true, "enable_native_text_upgrade", 31744, true)) {
            return true;
        }
        return false;
    }
}
