package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed;

import X.C882090YcG;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class VideoCachalotFeedViewModuleFactory implements IModule.IFactory {
    public static volatile VideoCachalotFeedViewModuleFactory LIZ;

    public static VideoCachalotFeedViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (VideoCachalotFeedViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new VideoCachalotFeedViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return UGCMonitor.TYPE_VIDEO;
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
        return new C882090YcG(feedViewConfig);
    }
}
