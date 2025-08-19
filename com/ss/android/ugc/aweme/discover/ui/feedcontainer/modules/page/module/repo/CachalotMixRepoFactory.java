package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.repo;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class CachalotMixRepoFactory implements IModule.IFactory {
    public static volatile CachalotMixRepoFactory LIZ;

    public static CachalotMixRepoFactory LIZ() {
        if (LIZ == null) {
            synchronized (CachalotMixRepoFactory.class) {
                if (LIZ == null) {
                    LIZ = new CachalotMixRepoFactory();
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
        return "dataRepo";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new CachalotMixRepoModule();
    }
}
