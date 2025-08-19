package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import com.ss.android.ugc.aweme.hubble.api.service.DefaultHubbleSearchServiceImpl;
import com.ss.android.ugc.aweme.setting.ab.LabelConfig;
import com.ss.android.ugc.aweme.setting.ab.SearchSuggestWordsSwitchSetting;

/* loaded from: classes36.dex */
public final class SearchSuggestWordsRegistry extends AbstractC761502rS {
    public static volatile SearchSuggestWordsRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static SearchSuggestWordsRegistry LJI() {
        if (LJFF == null) {
            synchronized (SearchSuggestWordsRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SearchSuggestWordsRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LJ;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        DefaultHubbleSearchServiceImpl.LJIIL().LJFF();
        return false;
    }

    public SearchSuggestWordsRegistry() {
        String switchLabel = ((LabelConfig) SearchSuggestWordsSwitchSetting.LIZIZ.getValue()).getSwitchLabel();
        switchLabel = switchLabel == null ? "首页搜索框下方展示推荐词" : switchLabel;
        this.LIZJ = "switch_search_suggest_word";
        this.LIZLLL = "switch_search_suggest_word";
        this.LJ = switchLabel;
    }
}
