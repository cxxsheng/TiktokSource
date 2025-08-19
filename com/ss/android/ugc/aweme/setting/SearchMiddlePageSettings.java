package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;

@SettingsKey("setting_search_middle_page_c2_config")
/* loaded from: classes14.dex */
public final class SearchMiddlePageSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final SearchMiddlePageSettingConfig DEFAULT;
    public static final SearchMiddlePageSettings INSTANCE = new SearchMiddlePageSettings();
    public static final List<String> imageList;
    public static final SearchMiddlePageSettingDetail value;

    @JvmStatic
    public static final SearchMiddlePageSettingDetail getConfig() {
        return value;
    }

    @JvmStatic
    public static final List<String> getImageList() {
        return imageList;
    }

    public final SearchMiddlePageSettingConfig getDEFAULT() {
        return DEFAULT;
    }

    public final SearchMiddlePageSettingDetail getValue() {
        return value;
    }

    static {
        SearchMiddlePageSettingConfig searchMiddlePageSettingConfig = new SearchMiddlePageSettingConfig();
        DEFAULT = searchMiddlePageSettingConfig;
        SearchMiddlePageSettingConfig searchMiddlePageSettingConfig2 = (SearchMiddlePageSettingConfig) SettingsManager.getInstance().getValueSafely("setting_search_middle_page_c2_config", SearchMiddlePageSettingConfig.class, searchMiddlePageSettingConfig);
        if (searchMiddlePageSettingConfig2 != null) {
            searchMiddlePageSettingConfig = searchMiddlePageSettingConfig2;
        }
        SearchMiddlePageSettingDetail searchMiddlePageSettingDetail = searchMiddlePageSettingConfig.getSearchMiddlePageSettingDetail();
        value = searchMiddlePageSettingDetail;
        ArrayList arrayList = new ArrayList();
        arrayList.add(searchMiddlePageSettingDetail.getSelectGuessViewTabImg());
        arrayList.add(searchMiddlePageSettingDetail.getSelectGuessViewTabNightImg());
        arrayList.add(searchMiddlePageSettingDetail.getSelectHotTabWithGuessViewImg());
        arrayList.add(searchMiddlePageSettingDetail.getSelectHotTabWithGuessViewNightImg());
        arrayList.add(searchMiddlePageSettingDetail.getSelectHotTabWithoutGuessViewImg());
        arrayList.add(searchMiddlePageSettingDetail.getSelectHotTabWithoutGuessViewNightImg());
        arrayList.add(searchMiddlePageSettingDetail.getNoDefaultLandingTabImg());
        arrayList.add(searchMiddlePageSettingDetail.getNoDefaultLandingTabNightImg());
        imageList = arrayList;
    }
}
