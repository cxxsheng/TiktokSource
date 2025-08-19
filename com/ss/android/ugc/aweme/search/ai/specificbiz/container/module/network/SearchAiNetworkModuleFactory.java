package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiNetworkModuleFactory implements IModule.IFactory {
    public static volatile SearchAiNetworkModuleFactory LIZ;

    public static SearchAiNetworkModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiNetworkModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiNetworkModuleFactory();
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
        return "SearchAiSseNetwork";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiSseNetworkModule();
    }
}
