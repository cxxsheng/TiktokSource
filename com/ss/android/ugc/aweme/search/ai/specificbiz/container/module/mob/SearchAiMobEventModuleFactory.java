package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.mob;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiMobEventModuleFactory implements IModule.IFactory {
    public static volatile SearchAiMobEventModuleFactory LIZ;

    public static SearchAiMobEventModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiMobEventModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiMobEventModuleFactory();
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
        return "SearchAiMobEventModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiMobEventModule();
    }
}
