package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topbar;

import X.C880090YXs;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class TopbarLayoutModuleFactory implements IModule.IFactory {
    public static volatile TopbarLayoutModuleFactory LIZ;

    public static TopbarLayoutModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (TopbarLayoutModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new TopbarLayoutModuleFactory();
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
        return "TopBarLayoutModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C880090YXs();
    }
}
