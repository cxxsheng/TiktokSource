package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.tab;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class DynamicTabModuleFactory implements IModule.IFactory {
    public static volatile DynamicTabModuleFactory LIZ;

    public static DynamicTabModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (DynamicTabModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new DynamicTabModuleFactory();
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
        return "DynamicTabModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new DynamicTabModule();
    }
}
