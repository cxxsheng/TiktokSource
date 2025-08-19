package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchGeneralOutFeedClientAiModuleFactory implements IModule.IFactory {
    public static volatile SearchGeneralOutFeedClientAiModuleFactory LIZ;

    public static SearchGeneralOutFeedClientAiModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchGeneralOutFeedClientAiModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchGeneralOutFeedClientAiModuleFactory();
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
        return "common_client_ai";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchGeneralOutFeedClientAiModule();
    }
}
