package com.ss.android.ugc.aweme.discover.discuss.module;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class DiscussFeedViewModuleFactory implements IModule.IFactory {
    public static volatile DiscussFeedViewModuleFactory LIZJ;
    public final String LIZ = "feed_view";
    public final String LIZIZ = "discuss";

    public static DiscussFeedViewModuleFactory LIZ() {
        if (LIZJ == null) {
            synchronized (DiscussFeedViewModuleFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new DiscussFeedViewModuleFactory();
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
        FeedViewConfig feedViewConfig;
        if (obj instanceof FeedViewConfig) {
            feedViewConfig = (FeedViewConfig) obj;
        } else {
            feedViewConfig = null;
        }
        return new DiscussFeedViewModule(feedViewConfig);
    }
}
