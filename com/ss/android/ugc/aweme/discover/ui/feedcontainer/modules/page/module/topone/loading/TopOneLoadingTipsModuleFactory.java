package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.loading;

import X.C1210370hUe;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public final class TopOneLoadingTipsModuleFactory implements IModule.IFactory {
    public static volatile TopOneLoadingTipsModuleFactory LIZ;

    public static TopOneLoadingTipsModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (TopOneLoadingTipsModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new TopOneLoadingTipsModuleFactory();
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
        return "TopOneLoadingTipsModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1210370hUe();
    }
}
