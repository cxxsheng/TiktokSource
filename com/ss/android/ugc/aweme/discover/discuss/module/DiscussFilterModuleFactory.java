package com.ss.android.ugc.aweme.discover.discuss.module;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class DiscussFilterModuleFactory implements IModule.IFactory {
    public static volatile DiscussFilterModuleFactory LIZJ;
    public final String LIZ = "DiscussFilterModule";
    public final String LIZIZ = "discuss";

    public static DiscussFilterModuleFactory LIZ() {
        if (LIZJ == null) {
            synchronized (DiscussFilterModuleFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new DiscussFilterModuleFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new DiscussFilterModule();
    }
}
