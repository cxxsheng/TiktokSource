package com.bytedance.ies.ad.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_ad_ecommerce_get_rit_by_logextra_test")
/* loaded from: classes.dex */
public final class SearchAdEcommerceGetRitByLogextraTest_AdSettings {
    public static final SearchAdEcommerceGetRitByLogextraTest_AdSettings INSTANCE = new SearchAdEcommerceGetRitByLogextraTest_AdSettings();

    @Group(isDefault = true, value = "对照组")
    public static final boolean defaultValue = true;

    public final boolean getDefaultValue() {
        return defaultValue;
    }

    public final boolean getInstance() {
        return SettingsManager.getInstance().getBooleanValue(SearchAdEcommerceGetRitByLogextraTest_AdSettings.class);
    }
}
