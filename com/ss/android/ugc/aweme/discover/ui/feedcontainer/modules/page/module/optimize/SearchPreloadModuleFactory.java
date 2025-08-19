package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.optimize;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class SearchPreloadModuleFactory implements IModule.IFactory {
    public static volatile SearchPreloadModuleFactory LIZ;

    public static SearchPreloadModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchPreloadModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchPreloadModuleFactory();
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
        return "SearchOptimizeModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchOptimizeModule(null);
    }
}
