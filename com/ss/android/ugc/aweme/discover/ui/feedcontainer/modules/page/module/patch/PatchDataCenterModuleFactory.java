package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.patch;

import X.C0YXX;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class PatchDataCenterModuleFactory implements IModule.IFactory {
    public static volatile PatchDataCenterModuleFactory LIZ;

    public static PatchDataCenterModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (PatchDataCenterModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new PatchDataCenterModuleFactory();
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
        return "PatchDataCenter";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C0YXX();
    }
}
