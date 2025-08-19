package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AiConversationDefaultViewModuleFactory implements IModule.IFactory {
    public static volatile AiConversationDefaultViewModuleFactory LIZ;

    public static AiConversationDefaultViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiConversationDefaultViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiConversationDefaultViewModuleFactory();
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
        return "AiConversationDefaultViewModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new AiConversationDefaultViewModule();
    }
}
