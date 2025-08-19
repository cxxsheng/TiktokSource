package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.model;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AiChatCardModelModuleFactory implements IModule.IFactory {
    public static volatile AiChatCardModelModuleFactory LIZ;

    public static AiChatCardModelModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiChatCardModelModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiChatCardModelModuleFactory();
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
        return "AiChatCardCommunicationModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new AiChatCardModelModule();
    }
}
