package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchMixInnerFeedRankFactory implements IModule.IFactory {
    public static volatile SearchMixInnerFeedRankFactory LIZ;

    public static SearchMixInnerFeedRankFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchMixInnerFeedRankFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchMixInnerFeedRankFactory();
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
        return "SearchMixInnerFeedRankModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchMixInnerFeedRankModule();
    }
}
