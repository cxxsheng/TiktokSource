package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob;

import X.C1186550gsE;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class MobForNewShowModuleFactory implements IModule.IFactory {
    public static volatile MobForNewShowModuleFactory LIZ;

    public static MobForNewShowModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (MobForNewShowModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new MobForNewShowModuleFactory();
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
        return "MobForNewShowModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C1186550gsE();
    }
}
