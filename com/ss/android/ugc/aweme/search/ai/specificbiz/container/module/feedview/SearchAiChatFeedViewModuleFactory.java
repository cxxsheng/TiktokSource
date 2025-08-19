package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiChatFeedViewModuleFactory implements IModule.IFactory {
    public static volatile SearchAiChatFeedViewModuleFactory LIZ;

    public static SearchAiChatFeedViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiChatFeedViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiChatFeedViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "ai_chat";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "feed_view";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        FeedViewConfig feedViewConfig;
        if (obj instanceof FeedViewConfig) {
            feedViewConfig = (FeedViewConfig) obj;
        } else {
            feedViewConfig = null;
        }
        return new SearchAiChatFeedViewModule(feedViewConfig);
    }
}
