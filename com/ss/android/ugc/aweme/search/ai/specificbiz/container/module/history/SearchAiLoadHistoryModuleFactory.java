package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiLoadHistoryModuleFactory implements IModule.IFactory {
    public static volatile SearchAiLoadHistoryModuleFactory LIZ;

    public static SearchAiLoadHistoryModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiLoadHistoryModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiLoadHistoryModuleFactory();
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
        return "SearchAiLoadHistoryModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiLoadHistoryModule();
    }
}
