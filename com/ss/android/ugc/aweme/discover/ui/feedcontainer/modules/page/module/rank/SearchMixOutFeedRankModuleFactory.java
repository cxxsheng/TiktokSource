package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchMixOutFeedRankModuleFactory implements IModule.IFactory {
    public static volatile SearchMixOutFeedRankModuleFactory LIZ;

    public static SearchMixOutFeedRankModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchMixOutFeedRankModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchMixOutFeedRankModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "ecom_rank_out";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchMixOutFeedRankModule();
    }
}
