package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.performance;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class IAiChatPerformanceModuleFactory implements IModule.IFactory {
    public static volatile IAiChatPerformanceModuleFactory LIZ;

    public static IAiChatPerformanceModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (IAiChatPerformanceModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new IAiChatPerformanceModuleFactory();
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
        return "IAiChatPerformanceModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new AiChatPerformanceModule();
    }
}
