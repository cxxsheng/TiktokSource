package com.ss.android.ugc.aweme.search.ai.sub.entity;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule;

/* loaded from: classes12.dex */
public class SearchAiEntityFeedViewModuleFactory implements IModule.IFactory {
    public static volatile SearchAiEntityFeedViewModuleFactory LIZ;

    public static SearchAiEntityFeedViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiEntityFeedViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiEntityFeedViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "ai_entity";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "feed_view";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        final FeedViewConfig feedViewConfig;
        if (obj instanceof FeedViewConfig) {
            feedViewConfig = (FeedViewConfig) obj;
        } else {
            feedViewConfig = null;
        }
        return new GeneralCachalotFeedViewModule(feedViewConfig) { // from class: X.02p6
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule
            public final String Z0() {
                return "a1128.b91781.c556164";
            }
        };
    }
}
