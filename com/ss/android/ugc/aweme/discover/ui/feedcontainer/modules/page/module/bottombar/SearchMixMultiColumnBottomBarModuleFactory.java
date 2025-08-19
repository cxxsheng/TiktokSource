package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.bottombar;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchMixMultiColumnBottomBarModuleFactory implements IModule.IFactory {
    public static volatile SearchMixMultiColumnBottomBarModuleFactory LIZ;

    public static SearchMixMultiColumnBottomBarModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchMixMultiColumnBottomBarModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchMixMultiColumnBottomBarModuleFactory();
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
        return "SearchMixMultiColumnBottomBarModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchMixMultiColumnBottomBarModule();
    }
}
