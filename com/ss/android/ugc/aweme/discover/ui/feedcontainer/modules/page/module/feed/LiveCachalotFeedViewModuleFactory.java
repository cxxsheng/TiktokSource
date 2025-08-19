package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class LiveCachalotFeedViewModuleFactory implements IModule.IFactory {
    public static volatile LiveCachalotFeedViewModuleFactory LIZ;

    public static LiveCachalotFeedViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (LiveCachalotFeedViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LiveCachalotFeedViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "live";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "feed_view";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new LiveCachalotFeedViewModule();
    }
}
