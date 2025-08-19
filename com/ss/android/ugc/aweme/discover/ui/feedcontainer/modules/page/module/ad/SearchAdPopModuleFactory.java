package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ad;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAdPopModuleFactory implements IModule.IFactory {
    public static volatile SearchAdPopModuleFactory LIZ;

    public static SearchAdPopModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAdPopModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAdPopModuleFactory();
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
        return "search_ad_pop";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAdPopModule();
    }
}
