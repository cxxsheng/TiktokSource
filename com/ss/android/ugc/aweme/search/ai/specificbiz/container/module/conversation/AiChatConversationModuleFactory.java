package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.conversation;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AiChatConversationModuleFactory implements IModule.IFactory {
    public static volatile AiChatConversationModuleFactory LIZ;

    public static AiChatConversationModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiChatConversationModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiChatConversationModuleFactory();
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
        return "AiChatConversationModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new AiChatConversationModule();
    }
}
