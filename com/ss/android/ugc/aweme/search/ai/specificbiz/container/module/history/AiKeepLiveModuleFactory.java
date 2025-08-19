package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AiKeepLiveModuleFactory implements IModule.IFactory {
    public static volatile AiKeepLiveModuleFactory LIZ;

    public static AiKeepLiveModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiKeepLiveModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiKeepLiveModuleFactory();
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
        return "AiKeepLiveModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new AiKeepLiveModule();
    }
}
