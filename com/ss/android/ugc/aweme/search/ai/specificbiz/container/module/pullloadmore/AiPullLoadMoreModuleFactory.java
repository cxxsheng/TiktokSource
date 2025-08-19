package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.pullloadmore;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AiPullLoadMoreModuleFactory implements IModule.IFactory {
    public static volatile AiPullLoadMoreModuleFactory LIZ;

    public static AiPullLoadMoreModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiPullLoadMoreModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiPullLoadMoreModuleFactory();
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
        return "PullRefreshModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new AiHistoryPullLoadMoreModule();
    }
}
