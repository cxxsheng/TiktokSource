package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiLegacyFeedViewModuleFactory implements IModule.IFactory {
    public static volatile SearchAiLegacyFeedViewModuleFactory LIZ;

    public static SearchAiLegacyFeedViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiLegacyFeedViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiLegacyFeedViewModuleFactory();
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
        return "SearchAiLegacyFeedViewModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiLegacyFeedViewModule();
    }
}
