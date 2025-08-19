package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("mp_xscreen_ue_opt")
/* loaded from: classes.dex */
public final class DisableOptimizeGestureSettingsConfig {

    @Group(isDefault = true, value = "不禁用")
    public static final boolean DEFAULT = false;
    public static final DisableOptimizeGestureSettingsConfig INSTANCE = new DisableOptimizeGestureSettingsConfig();

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean isDisable() {
        return SettingsManager.getInstance().getBooleanValue("mp_xscreen_ue_opt", false);
    }
}
