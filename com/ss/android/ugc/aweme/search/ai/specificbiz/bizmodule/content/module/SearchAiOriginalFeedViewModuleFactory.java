package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module;

import X.C0Z6X;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiOriginalFeedViewModuleFactory implements IModule.IFactory {
    public static volatile SearchAiOriginalFeedViewModuleFactory LIZ;

    public static SearchAiOriginalFeedViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiOriginalFeedViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiOriginalFeedViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "ai_chat_original_page";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "feed_view";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        OriginalPageFeedViewConfig originalPageFeedViewConfig;
        if (obj instanceof OriginalPageFeedViewConfig) {
            originalPageFeedViewConfig = (OriginalPageFeedViewConfig) obj;
        } else {
            originalPageFeedViewConfig = null;
        }
        return new C0Z6X(originalPageFeedViewConfig);
    }
}
