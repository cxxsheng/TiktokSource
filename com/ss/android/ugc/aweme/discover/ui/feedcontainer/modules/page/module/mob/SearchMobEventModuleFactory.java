package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob;

import X.C900150ZCw;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchMobEventModuleFactory implements IModule.IFactory {
    public static volatile SearchMobEventModuleFactory LIZ;

    public static SearchMobEventModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchMobEventModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchMobEventModuleFactory();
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
        return "SearchMobEvent";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C900150ZCw();
    }
}
