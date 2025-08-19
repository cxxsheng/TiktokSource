package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.bottom;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AiConversationAttachBottomModuleFactory implements IModule.IFactory {
    public static volatile AiConversationAttachBottomModuleFactory LIZ;

    public static AiConversationAttachBottomModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiConversationAttachBottomModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiConversationAttachBottomModuleFactory();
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
        return "AiConversationAttachBottomViewModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new AiConversationAttachBottomViewModule();
    }
}
