package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("use_max_include_time")
/* loaded from: classes.dex */
public final class MaximumDefaultTimeSelection {
    public static final MaximumDefaultTimeSelection INSTANCE = new MaximumDefaultTimeSelection();

    @Group(isDefault = true, value = "disable")
    public static final boolean VALUE = false;

    public final boolean getVALUE() {
        return VALUE;
    }

    public final boolean isEnabled() {
        return SettingsManager.getInstance().getBooleanValue("use_max_include_time", false);
    }
}
