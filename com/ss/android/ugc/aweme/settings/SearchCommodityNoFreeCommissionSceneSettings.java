package com.ss.android.ugc.aweme.settings;

import X.C01OR;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Set;

@SettingsKey("search_commodity_no_free_commission_scene_settings")
/* loaded from: classes.dex */
public final class SearchCommodityNoFreeCommissionSceneSettings {
    public static final SearchCommodityNoFreeCommissionSceneSettings INSTANCE = new SearchCommodityNoFreeCommissionSceneSettings();

    @Group(isDefault = true, value = "默认配置")
    public static final C01OR LIZ = new C01OR(null);

    public final Set<String> getNotFreeCommissionList() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C01OR c01or = LIZ;
        C01OR c01or2 = (C01OR) settingsManager.getValueSafely("search_commodity_no_free_commission_scene_settings", C01OR.class, c01or);
        if (c01or2 != null) {
            c01or = c01or2;
        }
        return c01or.LIZ();
    }
}
