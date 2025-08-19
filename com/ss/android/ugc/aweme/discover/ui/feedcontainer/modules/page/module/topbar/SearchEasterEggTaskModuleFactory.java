package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topbar;

import X.C761702rU;
import X.C880440YZb;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;

/* loaded from: classes12.dex */
public class SearchEasterEggTaskModuleFactory implements IModule.IFactory {
    public static volatile SearchEasterEggTaskModuleFactory LIZ;

    public static SearchEasterEggTaskModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchEasterEggTaskModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchEasterEggTaskModuleFactory();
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
        return "easter_egg";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        boolean z = obj instanceof C761702rU;
        return new C880440YZb();
    }
}
