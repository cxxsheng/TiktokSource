package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SingleCardCachalotFeedViewModuleFactory implements IModule.IFactory {
    public static volatile SingleCardCachalotFeedViewModuleFactory LIZ;

    public static SingleCardCachalotFeedViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SingleCardCachalotFeedViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SingleCardCachalotFeedViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "single_card";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "feed_view";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        final FeedViewConfig feedViewConfig;
        if (obj instanceof FeedViewConfig) {
            feedViewConfig = (FeedViewConfig) obj;
        } else {
            feedViewConfig = null;
        }
        return new CachalotFeedViewModule(feedViewConfig) { // from class: X.02p5
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
            public final String J0() {
                return "cachalot.container.single_card";
            }
        };
    }
}
