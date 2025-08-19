package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.appbar;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class GuideSearchModuleFactory implements IModule.IFactory {
    public static volatile GuideSearchModuleFactory LIZ;

    public static GuideSearchModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (GuideSearchModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new GuideSearchModuleFactory();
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
        return "GuideSearchModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new GuideSearchModule();
    }
}
