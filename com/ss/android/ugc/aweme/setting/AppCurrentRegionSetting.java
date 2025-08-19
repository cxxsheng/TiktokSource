package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("priority_region")
/* loaded from: classes.dex */
public final class AppCurrentRegionSetting {
    public static final AppCurrentRegionSetting INSTANCE = new AppCurrentRegionSetting();

    @Group("")
    public static final String priorityRegion = "";

    public final String getPriorityRegion() {
        return priorityRegion;
    }
}
