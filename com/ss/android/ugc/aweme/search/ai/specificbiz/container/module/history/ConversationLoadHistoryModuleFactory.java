package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class ConversationLoadHistoryModuleFactory implements IModule.IFactory {
    public static volatile ConversationLoadHistoryModuleFactory LIZ;

    public static ConversationLoadHistoryModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (ConversationLoadHistoryModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new ConversationLoadHistoryModuleFactory();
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
        return "ConversationLoadHistoryModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new ConversationLoadHistoryModule();
    }
}
