package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob;

import X.C1189970gxk;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class DeconstructSearchMobEventModuleFactory implements IModule.IFactory {
    public static volatile DeconstructSearchMobEventModuleFactory LIZ;

    public static DeconstructSearchMobEventModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (DeconstructSearchMobEventModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new DeconstructSearchMobEventModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "deconstruct";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "SearchMobEvent";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1189970gxk();
    }
}
