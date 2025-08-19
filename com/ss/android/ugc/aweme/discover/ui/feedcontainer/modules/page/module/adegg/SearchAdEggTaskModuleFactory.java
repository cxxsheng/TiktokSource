package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.adegg;

import X.C0YXO;
import X.C761602rT;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchAdEggTaskModuleFactory implements IModule.IFactory {
    public static volatile SearchAdEggTaskModuleFactory LIZ;

    public static SearchAdEggTaskModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchAdEggTaskModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchAdEggTaskModuleFactory();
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
        return "search_ad_egg";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        boolean z = obj instanceof C761602rT;
        return new C0YXO();
    }
}
