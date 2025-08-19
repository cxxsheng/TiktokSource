package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class PoiCachalotFeedViewModuleFactory implements IModule.IFactory {
    public static volatile PoiCachalotFeedViewModuleFactory LIZ;

    public static PoiCachalotFeedViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (PoiCachalotFeedViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new PoiCachalotFeedViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "poi";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "feed_view";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        FeedViewConfig feedViewConfig;
        if (obj instanceof FeedViewConfig) {
            feedViewConfig = (FeedViewConfig) obj;
        } else {
            feedViewConfig = null;
        }
        return new PoiCachalotFeedViewModule(feedViewConfig);
    }
}
