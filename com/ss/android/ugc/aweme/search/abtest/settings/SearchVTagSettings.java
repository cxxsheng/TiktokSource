package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_vtag_settings")
/* loaded from: classes17.dex */
public final class SearchVTagSettings {
    public static final SearchVTagSettings INSTANCE = new SearchVTagSettings();
    public static final SearchVTagSettingsData LIZ;

    public final SearchVTagSettingsData getSearchVTagSettingsData() {
        return LIZ;
    }

    static {
        SearchVTagSettingsData searchVTagSettingsData = new SearchVTagSettingsData(3, 8, true);
        SearchVTagSettingsData searchVTagSettingsData2 = (SearchVTagSettingsData) SettingsManager.getInstance().getValueSafely("search_vtag_settings", SearchVTagSettingsData.class, searchVTagSettingsData);
        if (searchVTagSettingsData2 != null) {
            searchVTagSettingsData = searchVTagSettingsData2;
        }
        LIZ = searchVTagSettingsData;
    }
}
