package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.playet;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class SearchPlayetRecommendModuleFactory implements IModule.IFactory {
    public static volatile SearchPlayetRecommendModuleFactory LIZ;

    public static SearchPlayetRecommendModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchPlayetRecommendModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchPlayetRecommendModuleFactory();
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
        return "search_playlet_recommend";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchPlayletRecommendModule();
    }
}
