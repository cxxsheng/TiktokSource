package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AiDrawerHistoryModuleFactory implements IModule.IFactory {
    public static volatile AiDrawerHistoryModuleFactory LIZ;

    public static AiDrawerHistoryModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiDrawerHistoryModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiDrawerHistoryModuleFactory();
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
        return "AiDrawerHistoryModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new AiDrawerHistoryModule();
    }
}
