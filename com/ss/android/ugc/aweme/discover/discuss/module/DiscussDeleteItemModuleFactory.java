package com.ss.android.ugc.aweme.discover.discuss.module;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class DiscussDeleteItemModuleFactory implements IModule.IFactory {
    public static volatile DiscussDeleteItemModuleFactory LIZ;

    public static DiscussDeleteItemModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (DiscussDeleteItemModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new DiscussDeleteItemModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "discuss";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "DeleteItemModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new DiscussDeleteItemModule();
    }
}
