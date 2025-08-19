package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.featurecenter;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchCommonFeatureModuleFactory implements IModule.IFactory {
    public static volatile SearchCommonFeatureModuleFactory LIZ;

    public static SearchCommonFeatureModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchCommonFeatureModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchCommonFeatureModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "common";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "common_feature";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchCommonFeatureModule();
    }
}
