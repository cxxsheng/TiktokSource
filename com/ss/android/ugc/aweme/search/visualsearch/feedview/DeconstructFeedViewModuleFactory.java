package com.ss.android.ugc.aweme.search.visualsearch.feedview;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class DeconstructFeedViewModuleFactory implements IModule.IFactory {
    public static volatile DeconstructFeedViewModuleFactory LIZ;

    public static DeconstructFeedViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (DeconstructFeedViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new DeconstructFeedViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "deconstruct";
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
        return new DeconstructFeedViewModule(feedViewConfig);
    }
}
