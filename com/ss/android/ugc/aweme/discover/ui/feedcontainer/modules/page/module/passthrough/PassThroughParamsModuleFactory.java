package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.passthrough;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class PassThroughParamsModuleFactory implements IModule.IFactory {
    public static volatile PassThroughParamsModuleFactory LIZ;

    public static PassThroughParamsModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (PassThroughParamsModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new PassThroughParamsModuleFactory();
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
        return "passThroughParamsModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new PassThroughParamsModule();
    }
}
