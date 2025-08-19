package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.widgetguide;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchMixHotSpotGuideModuleFactory implements IModule.IFactory {
    public static volatile SearchMixHotSpotGuideModuleFactory LIZ;

    public static SearchMixHotSpotGuideModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchMixHotSpotGuideModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchMixHotSpotGuideModuleFactory();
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
        return "SearchMixHotSpotGuideModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchMixHotSpotGuideModule();
    }
}
