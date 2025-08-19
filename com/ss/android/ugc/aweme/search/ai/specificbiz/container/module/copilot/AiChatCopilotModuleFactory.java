package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.copilot;

import X.C0ZHD;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes15.dex */
public class AiChatCopilotModuleFactory implements IModule.IFactory {
    public static volatile AiChatCopilotModuleFactory LIZ;

    public static AiChatCopilotModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiChatCopilotModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiChatCopilotModuleFactory();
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
        return "SearchAiCopilotStateModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C0ZHD c0zhd;
        if (!(obj instanceof C0ZHD) || (c0zhd = (C0ZHD) obj) == null) {
            c0zhd = new C0ZHD(false, 15);
        }
        return new AiChatCopilotStateModule(c0zhd);
    }
}
