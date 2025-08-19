package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules;

import X.C891840Yrz;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class OnlineGeneralFeedViewModuleFactory implements IModule.IFactory {
    public static volatile OnlineGeneralFeedViewModuleFactory LIZ;

    public static OnlineGeneralFeedViewModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (OnlineGeneralFeedViewModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new OnlineGeneralFeedViewModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "online_general_search";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "feed_view";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C891840Yrz();
    }
}
