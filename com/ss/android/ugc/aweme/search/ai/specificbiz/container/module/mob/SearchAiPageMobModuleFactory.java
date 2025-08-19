package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.mob;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiPageMobModuleFactory implements IModule.IFactory {
    public static volatile SearchAiPageMobModuleFactory LIZ;

    public static SearchAiPageMobModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiPageMobModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiPageMobModuleFactory();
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
        return "SearchAiPageMobModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiPageMobModule();
    }
}
