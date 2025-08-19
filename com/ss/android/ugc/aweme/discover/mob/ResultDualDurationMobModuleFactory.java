package com.ss.android.ugc.aweme.discover.mob;

import X.C0Y3O;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class ResultDualDurationMobModuleFactory implements IModule.IFactory {
    public static volatile ResultDualDurationMobModuleFactory LIZ;

    public static ResultDualDurationMobModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (ResultDualDurationMobModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new ResultDualDurationMobModuleFactory();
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
        return "ResultDualDurationMobModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C0Y3O();
    }
}
