package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob;

import X.C1210670hV8;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class SearchLoadmoreMobEventModuleFactory implements IModule.IFactory {
    public static volatile SearchLoadmoreMobEventModuleFactory LIZ;

    public static SearchLoadmoreMobEventModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchLoadmoreMobEventModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchLoadmoreMobEventModuleFactory();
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
        return "SearchLoadmoreMobEvent";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1210670hV8();
    }
}
