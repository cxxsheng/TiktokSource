package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class ConversationHistoryViewModuleFactory implements IModule.IFactory {
    public static volatile ConversationHistoryViewModuleFactory LIZ;

    public static ConversationHistoryViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (ConversationHistoryViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new ConversationHistoryViewModuleFactory();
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
        return "AiConversationHistoryViewModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new ConversationHistoryViewModule();
    }
}
