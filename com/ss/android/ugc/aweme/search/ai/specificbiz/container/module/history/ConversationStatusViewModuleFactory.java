package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;

/* loaded from: classes12.dex */
public class ConversationStatusViewModuleFactory implements IModule.IFactory {
    public static volatile ConversationStatusViewModuleFactory LIZ;

    public static ConversationStatusViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (ConversationStatusViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new ConversationStatusViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "ai_chat";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "status_view";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        StatusViewConfig statusViewConfig;
        if (obj instanceof StatusViewConfig) {
            statusViewConfig = (StatusViewConfig) obj;
        } else {
            statusViewConfig = null;
        }
        return new ConversationStatusViewModule(statusViewConfig);
    }
}
