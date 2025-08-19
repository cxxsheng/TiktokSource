package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.pitaya;

import X.C0Z1X;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchPitayaFeatureModuleFactory implements IModule.IFactory {
    public static volatile SearchPitayaFeatureModuleFactory LIZ;

    public static SearchPitayaFeatureModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchPitayaFeatureModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchPitayaFeatureModuleFactory();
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
        return "SearchPitayaFeatureModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C0Z1X();
    }
}
