package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob;

import X.C0ZA6;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class ExpSearchMobEventModuleFactory implements IModule.IFactory {
    public static volatile ExpSearchMobEventModuleFactory LIZ;

    public static ExpSearchMobEventModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (ExpSearchMobEventModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new ExpSearchMobEventModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "experience";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "SearchMobEvent";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C0ZA6();
    }
}
