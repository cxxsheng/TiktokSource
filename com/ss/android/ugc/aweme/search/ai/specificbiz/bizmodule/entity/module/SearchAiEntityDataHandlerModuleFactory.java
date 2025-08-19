package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.module;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class SearchAiEntityDataHandlerModuleFactory implements IModule.IFactory {
    public static volatile SearchAiEntityDataHandlerModuleFactory LIZ;

    public static SearchAiEntityDataHandlerModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiEntityDataHandlerModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiEntityDataHandlerModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "ai_entity";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "SearchAiEntityDataHandlerModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiEntityDataHandlerModule();
    }
}
