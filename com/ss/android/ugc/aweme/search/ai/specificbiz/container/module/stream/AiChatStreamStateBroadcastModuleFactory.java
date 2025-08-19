package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.stream;

import X.C1204970hLw;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AiChatStreamStateBroadcastModuleFactory implements IModule.IFactory {
    public static volatile AiChatStreamStateBroadcastModuleFactory LIZ;

    public static AiChatStreamStateBroadcastModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiChatStreamStateBroadcastModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiChatStreamStateBroadcastModuleFactory();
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
        return "AiChatStreamStateBroadcastModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1204970hLw();
    }
}
