package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.operation;

import X.C1207920hQh;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes15.dex */
public class AiChatOperationModuleFactory implements IModule.IFactory {
    public static volatile AiChatOperationModuleFactory LIZ;

    public static AiChatOperationModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AiChatOperationModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AiChatOperationModuleFactory();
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
        return "AiChatOperationModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        C1207920hQh c1207920hQh;
        if (obj instanceof C1207920hQh) {
            c1207920hQh = (C1207920hQh) obj;
        } else {
            c1207920hQh = null;
        }
        return new AiChatOperationModule(c1207920hQh);
    }
}
