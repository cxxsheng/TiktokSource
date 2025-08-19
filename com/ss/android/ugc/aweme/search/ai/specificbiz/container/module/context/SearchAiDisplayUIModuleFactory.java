package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.context;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiDisplayUIModuleFactory implements IModule.IFactory {
    public static volatile SearchAiDisplayUIModuleFactory LIZ;

    public static SearchAiDisplayUIModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiDisplayUIModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiDisplayUIModuleFactory();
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
        return "SearchAiContainerContextModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiContainerContextModule();
    }
}
