package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("ecom_search_entrance_info_settings")
/* loaded from: classes15.dex */
public final class EcomSearchEntranceInfoSettings {
    static {
        new EcomSearchEntranceInfoSettings();
    }

    @JvmStatic
    public static final boolean isOpen() {
        if (SettingsManager.getInstance().getIntValue("ecom_search_entrance_info_settings", 1) == 1) {
            return true;
        }
        return false;
    }
}
