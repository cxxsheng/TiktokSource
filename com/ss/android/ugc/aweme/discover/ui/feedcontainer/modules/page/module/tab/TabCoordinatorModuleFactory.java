package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.tab;

import X.C0ZCN;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class TabCoordinatorModuleFactory implements IModule.IFactory {
    public static volatile TabCoordinatorModuleFactory LIZ;

    public static TabCoordinatorModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (TabCoordinatorModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new TabCoordinatorModuleFactory();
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
        return "TabCoordinatorModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C0ZCN();
    }
}
