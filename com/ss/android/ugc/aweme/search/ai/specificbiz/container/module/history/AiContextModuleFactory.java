package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AiContextModuleFactory implements IModule.IFactory {
    public static volatile AiContextModuleFactory LIZ;

    public static AiContextModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiContextModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiContextModuleFactory();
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
        return "AiContextModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new AiContextModule();
    }
}
