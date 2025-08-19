package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.stream;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AiChatStreamStateModuleFactory implements IModule.IFactory {
    public static volatile AiChatStreamStateModuleFactory LIZ;

    public static AiChatStreamStateModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiChatStreamStateModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiChatStreamStateModuleFactory();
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
        return "AiChatStreamStateModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new AiChatStreamStateModule();
    }
}
