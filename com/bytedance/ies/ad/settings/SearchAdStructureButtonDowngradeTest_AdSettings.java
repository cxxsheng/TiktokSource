package com.bytedance.ies.ad.settings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("search_ad_structure_button_downgrade_test")
/* loaded from: classes.dex */
public final class SearchAdStructureButtonDowngradeTest_AdSettings {
    public static final SearchAdStructureButtonDowngradeTest_AdSettings INSTANCE = new SearchAdStructureButtonDowngradeTest_AdSettings();

    @Group(isDefault = true, value = "对照组")
    public static final boolean defaultValue = true;

    public final boolean getDefaultValue() {
        return defaultValue;
    }

    public final boolean getInstance() {
        return ABManager.getInstance().getBooleanValue(SearchAdStructureButtonDowngradeTest_AdSettings.class);
    }
}
