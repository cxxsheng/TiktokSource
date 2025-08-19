package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.dynamic;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class SearchAiDynamicModuleFactory implements IModule.IFactory {
    public static volatile SearchAiDynamicModuleFactory LIZ;

    public static SearchAiDynamicModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiDynamicModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiDynamicModuleFactory();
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
        return "SearchAiDynamicModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiDynamicModule();
    }
}
