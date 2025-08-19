package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiStateModuleFactory implements IModule.IFactory {
    public static volatile SearchAiStateModuleFactory LIZ;

    public static SearchAiStateModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiStateModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiStateModuleFactory();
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
        return "SearchAiStateModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiStateModule();
    }
}
