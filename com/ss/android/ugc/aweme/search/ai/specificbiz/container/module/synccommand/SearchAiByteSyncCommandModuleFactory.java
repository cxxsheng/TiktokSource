package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAiByteSyncCommandModuleFactory implements IModule.IFactory {
    public static volatile SearchAiByteSyncCommandModuleFactory LIZ;

    public static SearchAiByteSyncCommandModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiByteSyncCommandModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiByteSyncCommandModuleFactory();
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
        return "SearchAiByteSyncCommandModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiByteSyncCommandModule();
    }
}
