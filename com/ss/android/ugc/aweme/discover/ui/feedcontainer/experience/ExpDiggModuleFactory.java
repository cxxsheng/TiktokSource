package com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class ExpDiggModuleFactory implements IModule.IFactory {
    public static volatile ExpDiggModuleFactory LIZ;

    public static ExpDiggModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (ExpDiggModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new ExpDiggModuleFactory();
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
        return "digg_module";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new ExpDiggModule();
    }
}
