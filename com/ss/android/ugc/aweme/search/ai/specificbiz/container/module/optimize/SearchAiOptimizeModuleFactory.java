package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.optimize;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class SearchAiOptimizeModuleFactory implements IModule.IFactory {
    public static volatile SearchAiOptimizeModuleFactory LIZ;

    public static SearchAiOptimizeModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiOptimizeModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiOptimizeModuleFactory();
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
        return "SearchAiOptimizeModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiOptimizeModule(0);
    }
}
