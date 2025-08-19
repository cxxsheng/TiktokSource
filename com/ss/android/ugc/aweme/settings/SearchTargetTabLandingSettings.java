package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("ecom_search_landing_target_tab_switch")
/* loaded from: classes.dex */
public final class SearchTargetTabLandingSettings {
    static {
        new SearchTargetTabLandingSettings();
    }

    @JvmStatic
    public static final boolean isOpen() {
        if (SettingsManager.getInstance().getIntValue("ecom_search_landing_target_tab_switch", 1) == 1) {
            return true;
        }
        return false;
    }
}
