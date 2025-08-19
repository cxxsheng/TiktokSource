package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.like;

import X.C880070YXq;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class AutoPlayModuleFactory implements IModule.IFactory {
    public static volatile AutoPlayModuleFactory LIZ;

    public static AutoPlayModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (AutoPlayModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new AutoPlayModuleFactory();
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
        return "update_like";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C880070YXq();
    }
}
