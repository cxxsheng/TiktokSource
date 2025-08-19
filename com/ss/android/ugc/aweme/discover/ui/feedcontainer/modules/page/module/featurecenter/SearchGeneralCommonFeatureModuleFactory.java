package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.featurecenter;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchGeneralCommonFeatureModuleFactory implements IModule.IFactory {
    public static volatile SearchGeneralCommonFeatureModuleFactory LIZ;

    public static SearchGeneralCommonFeatureModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchGeneralCommonFeatureModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchGeneralCommonFeatureModuleFactory();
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
        return "general_common_feature";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchGeneralCommonFeatureModule();
    }
}
