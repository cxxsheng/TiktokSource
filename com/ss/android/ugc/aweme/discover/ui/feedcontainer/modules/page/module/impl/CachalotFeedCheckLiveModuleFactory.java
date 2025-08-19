package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class CachalotFeedCheckLiveModuleFactory implements IModule.IFactory {
    public static volatile CachalotFeedCheckLiveModuleFactory LIZ;

    public static CachalotFeedCheckLiveModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (CachalotFeedCheckLiveModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new CachalotFeedCheckLiveModuleFactory();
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
        return "feed_check_live";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new CachalotFeedCheckLiveModule();
    }
}
