package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class ExpCachalotFeedViewModuleFactory implements IModule.IFactory {
    public static volatile ExpCachalotFeedViewModuleFactory LIZ;

    public static ExpCachalotFeedViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (ExpCachalotFeedViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new ExpCachalotFeedViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "experience";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "feed_view";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new ExpCachalotFeedViewModule();
    }
}
