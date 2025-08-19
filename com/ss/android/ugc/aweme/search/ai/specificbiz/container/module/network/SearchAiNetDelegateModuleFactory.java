package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiNetDelegateModuleFactory implements IModule.IFactory {
    public static volatile SearchAiNetDelegateModuleFactory LIZ;

    public static SearchAiNetDelegateModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiNetDelegateModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiNetDelegateModuleFactory();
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
        return "SearchAiNetRequestModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiNetDelegateModule();
    }
}
