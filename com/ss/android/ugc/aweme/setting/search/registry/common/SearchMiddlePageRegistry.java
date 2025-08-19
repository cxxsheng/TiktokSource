package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.search.ISearchService;

/* loaded from: classes18.dex */
public final class SearchMiddlePageRegistry extends AbstractC761502rS {
    public static volatile SearchMiddlePageRegistry LJFF;
    public final String LIZJ = "switch_search_middle_page_settings";
    public final String LIZLLL = "switch_search_middle_page_settings";
    public final String LJ = "搜索中间页猜你想看";

    public static SearchMiddlePageRegistry LJI() {
        if (LJFF == null) {
            synchronized (SearchMiddlePageRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SearchMiddlePageRegistry();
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
        if (ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn() && ISearchService.Companion.LIZ(ISearchService.LIZ).LLLIIII()) {
            return true;
        }
        return false;
    }
}
