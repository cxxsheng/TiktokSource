package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("search_commodity_live_no_free_commission_settings")
/* loaded from: classes.dex */
public final class SearchCommodityLiveNoFreeCommissionSettings {
    static {
        new SearchCommodityLiveNoFreeCommissionSettings();
    }

    @JvmStatic
    public static final boolean isOpen() {
        if (SettingsManager.getInstance().getIntValue("search_commodity_live_no_free_commission_settings", 1) == 1) {
            return true;
        }
        return false;
    }
}
